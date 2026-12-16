# Waste Management Tracking System

A Java console application that models household waste registration, waste collection records and eco-impact reporting. Developed as a university object-oriented programming project and recovered for my software development portfolio.

**Author:** Bokang Kelebonye  
**Institution:** Eduvos, BSc Computer Science  
**Academic project date:** 13 March 2026 (date recorded in the original report)

## Overview

The application provides a menu-driven environment for registering households and waste collectors, recording categorized waste, calculating household eco-impact scores, and producing an aggregate system report.

It demonstrates how a real-world sustainability scenario can be represented using Java classes, interfaces, enumerations, collections and procedural menu control. It is an academic prototype, not a production waste management or environmental measurement platform.

## Features

- Register households with an identifier, head-of-household name, contact number and address.
- Register waste collectors with a generated identifier, name and service area.
- Record waste items against a selected household, including type and weight in kilograms.
- View waste submissions by household.
- Calculate individual household and system-wide eco-impact scores.
- Report registered household and collector totals, waste weight by category (kilograms and metric tons), and category-level eco-impact.
- Validate menu choices, non-empty item names, waste category choices and positive numeric weights in parts of the menu.

## Technology stack

| Technology | Purpose |
| --- | --- |
| Java | Application and domain logic |
| Java SE collections and Scanner | In-memory records and console input |
| Apache Maven | Project build configuration |
| Apache NetBeans | Original development environment |

The original POM targets **Java 25** and declares no third-party application dependencies. The recovered source was separately compiled and tested with Java 21; the original Maven configuration was preserved.

## Getting started

Install a JDK compatible with the original Maven configuration (Java 25), and Apache Maven. From the folder containing `pom.xml`:

```bash
java -version
mvn -version
mvn clean compile
java -cp target/classes com.mycompany.wastemanagementtrackingsystem.WasteManagementTrackingSystem
```

Alternatively, open the project folder in NetBeans as a Maven project, select a Java 25 JDK and run the main class.

For Windows PowerShell users with a Java 21 JDK who only want to reproduce the compatibility compilation:

```powershell
New-Item -ItemType Directory -Force build | Out-Null
$sources = Get-ChildItem src/main/java -Recurse -Filter *.java |
    ForEach-Object { $_.FullName }
javac -encoding UTF-8 -source 21 -target 21 -d build $sources
java -cp build com.mycompany.wastemanagementtrackingsystem.WasteManagementTrackingSystem
```

Enter one option at a time in an interactive terminal. Use fictional contact details and addresses.

## Example workflow

1. Register a fictional household (option 1).
2. Register a fictional collector (option 2).
3. Submit a 5 kg recyclable item for the household (option 3).
4. View the recorded item (option 4).
5. Calculate the eco-impact total (option 5).
6. View the system report (option 6).
7. Exit (option 7).

For 5 kg of recyclable waste, the original formula calculates 10.0 GSP; the report displays 0.005 metric tons.

## Eco-impact model

The original project calculates the impact as weight in kilograms multiplied by the category factor:

| Category | Factor |
| --- | ---: |
| Solid | 1.2 |
| Organic | 1.0 |
| Recyclable | 2.0 |
| Liquid | 1.1 |
| Hazardous | 3.0 |

GSP is the scoring unit used in the application. The factors are retained from the academic model and have not been independently validated as environmental metrics.

## Project structure

```text
.
|-- pom.xml
|-- README.md
|-- .gitignore
|-- docs/
|   |-- SECURITY.md
|   `-- VALIDATION.md
`-- src/main/java/com/mycompany/wastemanagementtrackingsystem/
    |-- WasteManagementTrackingSystem.java
    |-- exception/
    |   `-- InvalidWeightException.java
    |-- model/
    |   |-- Collector.java
    |   |-- Household.java
    |   |-- WasteItem.java
    |   `-- WasteType.java
    |-- myInterface/
    |   `-- EcoCalculable.java
    |-- service/
    |   |-- HouseholdService.java
    |   `-- WasteService.java
    `-- util/
        `-- InputValidator.java
```

The entry point handles the console menu and coordinates the services. Models represent the business entities; `WasteItem` implements the `EcoCalculable` interface. Services use in-memory lists to retain records during the session. The original custom exception and validator are included, although the main menu does not currently use them.

## Validation and known limitations

- All ten recovered Java source files compiled successfully using Java 21, with one lint warning.
- The interactive registration-to-report workflow passed using fictional data.
- Model-level checks covered all five multipliers and separate household totals.
- Records are not persisted to a database or file. They disappear when the process exits.
- Household registration uses a second Scanner over standard input, which can fail on redirected input. Some numeric selections lack robust validation.
- Collectors are registered separately; the current implementation does not assign them to individual waste submissions.
- This prototype has no authentication or access-control layer.

See [validation details](docs/VALIDATION.md) and [security review](docs/SECURITY.md).

## Academic provenance

Recovered from the original NetBeans project directory `JAVA/NetBeansProjects/wasteManagementTrackingSystem/` in the supplied Java coursework archive. The assignment report records the module code as **ITOOA3-11**; its filename instead begins with **ITJVA3-12**. The official module identifier and submission deadline have not been independently confirmed.

The ten Java source files and original Maven POM are preserved byte for byte. Portfolio documentation and ignore rules were added separately. Generated binaries, unrelated coursework, and the original assignment report containing academic identifiers were excluded.

No open-source license has been added; no licensing choice was inferred from the coursework.
