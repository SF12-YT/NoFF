# NoFF Diagnostic FGS Probe — scaffold only

This repository contains an isolated Android build scaffold for the Priority 1
Foreground Service (FGS) feasibility diagnostic. It is not the NoFF production
application and does not implement a diagnostic probe.

## Scope

- Four compile profiles: API 28, API 31, API 35 FGS, and API 36 FGS.
- Android Gradle Plugin 9.0.1, Gradle 9.1.0, JDK 17.
- compileSdk 36 and Build Tools 36.0.0.
- Application ID: `org.noff.diag.fgsprobe`.
- Minimum SDK: API 28.

## Explicitly absent

There is no Activity, Service, foreground-service declaration, runtime permission
request, socket, endpoint client, telemetry, lifecycle measurement, Doze control,
or probe behaviour. No native code or third-party dependencies are included.
This scaffold cannot perform the FGS diagnostic.

## Build

The GitHub Actions workflow at
`.github/workflows/diagnostic-fgsprobe.yml` is manually dispatched and runs
`gradle --no-daemon --stacktrace assemble` using the pinned toolchain above.
The workflow has not yet been validated by a successful build.

## Governance

Build 1 and diagnostic probe implementation remain unauthorised. This scaffold
must not be expanded into probe behaviour, production integration, or a
dependency-bearing project without the required explicit authorisation and
joint technical review.
