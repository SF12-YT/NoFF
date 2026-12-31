# Scope boundary — Priority 1 diagnostic FGS scaffold

Status: scaffold authorised; probe implementation not authorised.

## Included

- Isolated Gradle Android application project.
- Package/application ID `org.noff.diag.fgsprobe`.
- Four API target profiles: 28, 31, 35, and 36.
- JDK 17 / Gradle 9.1.0 / AGP 9.0.1 / compileSdk 36 baseline.
- Minimal manifest with no service components.

## Excluded

- Any Activity or user interface.
- Any Service or foreground-service type/permission declaration.
- Notification channels or notification behaviour.
- Boot receivers, alarms, jobs, wake locks, battery-optimisation requests.
- Doze or Samsung battery-setting manipulation.
- TCP/UDP sockets, endpoint sink, network callbacks or handoff logic.
- Probe sequencing, JSONL logging, hash chains, checkpoints or evidence export.
- Native libraries, Hev, gVisor, Snow, Noise, relay, TUN or production code.
- Signing keys, release configuration, publishing or Play integration.

## Gate

A successful scaffold build would prove only that these project profiles compile.
It would not establish FGS feasibility, uninterrupted execution, network
reliability, Doze behaviour, or Samsung/OEM behaviour. Any implementation of
the diagnostic probe requires separate explicit authorisation.
