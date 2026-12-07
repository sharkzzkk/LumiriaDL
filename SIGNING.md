# Android release signing

Release signing is intentionally kept out of Git. The Gradle build reads `keystore.properties` when it exists; copy `keystore.properties.example` for local builds and fill it with the path and passwords for your keystore.

For GitHub Actions, configure these repository secrets:

- `ANDROID_KEYSTORE_BASE64`: base64-encoded `.jks` or `.keystore` file
- `ANDROID_KEYSTORE_PASSWORD`: keystore password
- `ANDROID_KEY_ALIAS`: signing key alias
- `ANDROID_KEY_PASSWORD`: signing key password

The workflow `.github/workflows/android-release.yml` reconstructs the keystore temporarily, creates `keystore.properties`, builds `genericRelease`, and uploads the signed APK as a workflow artifact. Neither the keystore nor `keystore.properties` is committed.
