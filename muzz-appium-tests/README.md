# Muzz Technical Test - Candidate 2 Version

Alternate implementation of the Muzz technical test using **Appium + Java + JUnit 5**.

## Overview
This project automates the Android app's login and profile scenarios using Appium.

## Tools
- Java 11
- Appium Java Client 9.x
- JUnit 5
- Selenium 4.x
- Maven

## Run
1. Build the original Muzz app (`./gradlew assembleDebug`).
2. Edit the APK path inside `BaseTest.java`.
3. Run Appium: `appium`
4. Execute tests:
   ```bash
   mvn test
   ```

## Scenarios
1. Login screen visible on open
2. Wrong username / wrong password errors
3. Successful login → Profiles screen
4. Like/Pass profiles updates counters
5. Error/Retry when offline
