# GravelHub for Android

A native Android client for GravelHub, built with Java and Android XML layouts. The current version loads tour names from the Spring Boot API (`GET /api/tours`) in the background using `CompletableFuture` and displays them in a list.

## Run locally on macOS

1. Start PostgreSQL and the Spring Boot backend using the project's backend setup. From the directory containing the backend's `pom.xml`, run `./mvnw spring-boot:run` if the Maven wrapper is available, or `mvn spring-boot:run` with Maven installed.
2. Check that the backend returns `HTTP 200` and a JSON array:

   ```bash
   curl -i --max-time 5 http://127.0.0.1:8080/api/tours
   ```

3. Open the repository's `android/` directory in Android Studio. In **Tools → Device Manager**, start an Android virtual device. Choose an ARM64 system image on an Apple Silicon Mac.
4. With the emulator running, forward its port 8080 to port 8080 on the Mac:

   ```bash
   "$HOME/Library/Android/sdk/platform-tools/adb" -e reverse tcp:8080 tcp:8080
   "$HOME/Library/Android/sdk/platform-tools/adb" -e reverse --list
   ```

   If your Android SDK is installed elsewhere, use its `platform-tools/adb` path. The second command should list `tcp:8080 tcp:8080`.
5. Select the emulator and click **Run** in Android Studio. The debug app connects to `http://127.0.0.1:8080/api/tours`. The React frontend is optional for running the Android client.

## Check the connection

- If the API returns `[]`, create a tour in the web app, then reopen the Android app to load the updated list.
- If the Android app reports a loading error, filter Logcat with `tag:GravelHub`. For a connection error, check the API on the Mac and run the port forwarding commands again, especially after restarting the emulator.
- If Logcat reports that cleartext HTTP is blocked, confirm that you are running the `debug` build and that its manifest at `app/src/debug/AndroidManifest.xml` enables local HTTP.
