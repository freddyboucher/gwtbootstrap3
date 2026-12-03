# Releasing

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
