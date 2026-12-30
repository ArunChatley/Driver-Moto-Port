# Driver-Moto-Port

Driver-Moto-Port is a legacy Android app (Java) for driver-side trip workflows, built as a portfolio project. The codebase includes screens for login and sign-up, OTP verification, vehicle selection and details, document uploads, trip details and history, earnings and wallet, notifications, and profile settings.

## Features (from the code)

- Driver login, sign-up, OTP, and forgot-password screens
- Vehicle selection, vehicle details, and document-upload screens
- Trip detail and trip-history screens
- Earnings and wallet screens
- Notifications and settings screens
- Google Maps integration (`play-services-maps`)

## Tech stack

- Java, Android SDK (compile/target SDK 28, min SDK 21)
- Gradle with AndroidX (AppCompat, Material, RecyclerView, CardView, ConstraintLayout)
- Retrofit 2 with Gson converter, OkHttp logging interceptor
- Glide and Picasso for image loading
- Google Play Services Maps and Location
- Package: `com.appzilla.drivermotoport`

## Project structure

```text
app/                 Android application module
  src/main/java/     Java source (activities, adapters, models, APIs)
  src/main/res/      Layouts, drawables, and other resources
build.gradle         Top-level build configuration
settings.gradle      Module settings
gradlew / gradlew.bat  Gradle wrapper
```

## Getting started

1. Clone this repository.
2. Open the project in Android Studio.
3. Let Gradle sync and download dependencies (an older Gradle/Android plugin version is used, so a compatible JDK/Android Studio setup may be needed).
4. Run the `app` configuration on an emulator or device.

> Note: This is a legacy/portfolio project from the 2018-2021 era. Backend endpoints referenced in the code may no longer be available, and the project is shared for reference rather than active production use.

## Author

Arun Kumar
