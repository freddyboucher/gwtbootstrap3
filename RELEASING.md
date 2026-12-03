# Releasing

## Publishing to Maven Central

The project's real groupId stays `org.gwtbootstrap3` in every POM in this
repo - that never changes. But Maven Central ties publishing rights to a
*verified namespace*, and the only one verified here is
`io.github.freddyboucher` (verified via the `freddyboucher` GitHub account).
So the same already-built jars get republished under different coordinates
through a small set of standalone wrapper projects in `central-publish/`,
one per published module (`gwtbootstrap3`, `gwtbootstrap3-extras`). These
wrappers are intentionally **not** listed in the root `pom.xml`'s
`<modules>` - they never participate in the normal build, and nothing about
the real module POMs changes.

Each wrapper has no sources of its own: it unpacks the real module's
already-built jar into its own `target/classes` (so the normal
`maven-jar-plugin` re-zips that exact class content as its main artifact)
and attaches the real module's sources/javadoc jars as classified artifacts
via `build-helper-maven-plugin`. `gwtbootstrap3-extras`'s wrapper depends on
the republished `io.github.freddyboucher:gwtbootstrap3`, not the real
`org.gwtbootstrap3:gwtbootstrap3` (which is never published).

One-time setup (per machine, not committed to the repo):

1. A Sonatype Central Portal account (https://central.sonatype.com) with the
   `io.github.freddyboucher` namespace verified.
2. A user token generated from the Central Portal account, added to
   `~/.m2/settings.xml`:

   ```xml
   <servers>
     <server>
       <id>central</id>
       <username>TOKEN_USERNAME</username>
       <password>TOKEN_PASSWORD</password>
     </server>
   </servers>
   ```

3. A GPG key pair, with the public key published to a keyserver (e.g.
   `keys.openpgp.org`). The release build signs every artifact with it
   (`gpg-agent` handles the passphrase, or pass `-Dgpg.passphrase=...`).

To publish a release (once the version is set, no `-SNAPSHOT`):

1. In each `central-publish/<module>/pom.xml`, update `<version>` and
   `<upstream.version>` to the release being published (e.g. both to
   `1.0.13`), and `<scm><tag>` if it should point at the release tag.

2. Build the real modules first, with sources and javadoc attached:

   ```
   mvn -pl gwtbootstrap3,gwtbootstrap3-extras -am clean package \
     source:jar-no-fork javadoc:jar \
     -Dmaven.javadoc.failOnError=false -Ddoclint=none -DskipTests
   ```

3. Publish each wrapper, in dependency order (core before extras):

   ```
   mvn -f central-publish/gwtbootstrap3/pom.xml -Prelease clean deploy
   mvn -f central-publish/gwtbootstrap3-extras/pom.xml -Prelease clean deploy
   ```

   This signs the jar/sources/javadoc and uploads a bundle to the Central
   Portal, where it's validated automatically and published. Check progress
   at https://central.sonatype.com/publishing.

## Deploying the demo to App Engine

Starting with release 1.0.13, every release gets a permanent, version-pinned
demo deployment on App Engine (project `gwtbootstrap3-516608`). The handlers
serving the compiled demo live in `gwtbootstrap3-demo/src/main/webapp/app.yaml`.

Steps, once the release version is set (no `-SNAPSHOT`) and the reactor builds:

1. Build the demo module and its dependencies:

   ```
   mvn -pl gwtbootstrap3-demo -am clean package
   ```

2. Deploy the compiled webapp as a new, permanent App Engine version. Use the
   release version with dots replaced by dashes as the App Engine version id
   (App Engine ids can't contain dots), and `--no-promote` so this version stays
   reachable forever without becoming the one served at the project's default
   hostname:

   ```
   gcloud app deploy gwtbootstrap3-demo/target/gwtbootstrap3-demo-<VERSION>/app.yaml \
     --project=gwtbootstrap3-516608 \
     --version=<VERSION-WITH-DASHES> \
     --no-promote \
     --quiet
   ```

   Example for 1.0.13: `--version=1-0-13`.

3. The deployed version is then permanently reachable at:

   ```
   https://<VERSION-WITH-DASHES>-dot-gwtbootstrap3-516608.uc.r.appspot.com
   ```

4. Add that URL as a `Demo` link under the release's bullet in the
   `### Final Release` section of `README.md`.
