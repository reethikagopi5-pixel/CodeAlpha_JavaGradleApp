# CodeAlpha_JavaGradleApp

**CodeAlpha DevOps Internship — Task 3: Java Application using Gradle**

A small Java inventory-management application, built and tested with Gradle, with a
GitHub Actions CI/CD pipeline for continuous build/test/delivery.

## 📁 Project Structure
```
CodeAlpha_JavaGradleApp/
├── build.gradle                # Build config: plugins, dependencies, test setup
├── settings.gradle             # Project name
├── gradlew / gradlew.bat       # Gradle wrapper (no local Gradle install needed)
├── gradle/wrapper/             # Wrapper jar + version config
├── src/
│   ├── main/java/com/codealpha/app/
│   │   ├── App.java                # Entry point / demo
│   │   └── InventoryService.java   # Core business logic
│   └── test/java/com/codealpha/app/
│       └── InventoryServiceTest.java  # JUnit 5 unit tests
└── .github/workflows/ci.yml    # CI/CD pipeline (GitHub Actions)
```

## 🚀 How to Run

```bash
# Build the project (downloads dependencies automatically)
./gradlew build

# Run the app
./gradlew run

# Run the test suite
./gradlew test
```

Expected output from `./gradlew run`:
```
=== CodeAlpha DevOps - Inventory Demo (Java + Gradle) ===
Docker Images in stock: 40
Jenkins Nodes in stock: 5
Distinct items tracked: 2
Total units in inventory: 45
Build successful. Gradle + Java DevOps pipeline verified.
```

## ✅ What's Demonstrated
- **Dependency management**: JUnit 5 pulled in cleanly via `build.gradle` (BOM-managed versions)
- **Automated builds**: `./gradlew build` compiles, tests, and packages a runnable JAR
- **Continuous Integration**: `.github/workflows/ci.yml` runs on every push/PR — builds, tests,
  and uploads the JAR + test reports as pipeline artifacts
- **Continuous Delivery readiness**: the packaged JAR (`build/libs/*.jar`) is a deployable
  artifact ready to hand off to a deployment stage (e.g. Docker, Azure App Service)
- Clean separation of `main` and `test` source sets, standard Gradle project layout

## 🔗 Extending into full CD
To turn this into a complete CD pipeline, a deploy job could be added to `ci.yml` that:
1. Builds a Docker image from the packaged JAR (see `CodeAlpha_DockerWebServer` for a
   Dockerfile pattern), and
2. Pushes it to a registry / deploys it (see `CodeAlpha_AzureCICD` for an Azure deployment
   pipeline that does exactly this).

## 📤 Submission
This repo is submitted as part of the **CodeAlpha DevOps Internship** (Task 3).
