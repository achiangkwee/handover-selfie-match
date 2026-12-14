# handover-selfie-match

Compares a live capture with one reference photo for the driver and says pass or fail, with the reason.

## Decisions

**Everything runs on the device.** At handover the desk compares the person collecting the car with the booking photo. A phone at the handover desk should keep working when the network does not, and biometric images should not travel for a simple check.

**Liveness before the match.** A spoof should never get a similarity score to argue about.

**One thing per project.** Both images go through `FaceDetector.detect`, each must contain exactly one face, the live one has to clear the liveness limit, and then the two templates are compared with `FaceDetector.similarity`. Liveness is checked before the match on purpose, so a spoof never gets a similarity score.

**Thresholds live in one file.** `Policy.kt`, because the right numbers depend on your cameras: 0.82 for matching and 0.55 for liveness are where I started.

**Sunglasses on the forecourt are a classic failure. Ask people to take them off before the capture, not after the miss.**

## Setup

Grab `facerecognitionsdk.aar` from https://github.com/FaceOnLive/Face-Recognition-SDK-Android and drop it in `app/libs/`. Copy `local.properties.example` to `local.properties` and set `face.license`. Licences are issued against a machine code (see `FaceSdk.machineCode`). Open the folder in Android Studio (Hedgehog or newer, JDK 17) and let Gradle sync. Plug in an arm64 phone and run the `app` configuration. Pick a reference photo and a live photo; the result shows up under the buttons.

## Credit and related

FaceOnLive provides the engine ([Android](https://github.com/FaceOnLive/Face-Recognition-SDK-Android), [liveness](https://github.com/FaceOnLive/Face-Liveness-Detection-SDK-Android)); this project is the use-case code on top of it.

Need the document step as well? See [idv-agent](https://github.com/faceonlive/idv-agent), an identity-verification agent from FaceOnLive that runs document, liveness and face match as one flow.
