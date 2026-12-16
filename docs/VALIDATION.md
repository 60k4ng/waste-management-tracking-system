# Validation report

**Date:** 16 December 2026

## Source and build

- Original Java source files: 10.
- Original Maven POM: preserved, with Java 25 as the configured compiler release.
- Available compiler: OpenJDK 21.0.13.1, invoked directly through the JDK compiler module.
- Compilation result: **PASS** (exit code 0, 12 generated class files including compiler-generated classes).
- One lint warning: the custom `InvalidWeightException` has no `serialVersionUID`.
- Java 25 Maven build: **not run** (Java 25 and Maven were unavailable in the validation workspace).
- The workspace's Java 21 runtime lacked support for the compiler's `--release 21` mode; `-source 21 -target 21` with its installed Java 21 classes was used instead.

Compilation command from the project root, using the available compiler module:

```bash
mkdir -p build
java -m jdk.compiler/com.sun.tools.javac.Main -encoding UTF-8 \
  -source 21 -target 21 -Xlint:all -d build \
  $(find src/main/java -name '*.java')
```

## Smoke checks

| Check | Result |
| --- | --- |
| Start menu, collector registration and clean exit | PASS |
| No-household submission/view branches; empty totals and report | PASS |
| Interactive household and collector registration | PASS |
| Empty item name, invalid numeric category, nonnumeric and zero weight rejection | PASS |
| Submit and view a 5 kg recyclable item | PASS |
| Household and grand total: 10.0 GSP | PASS |
| Report: one household, one collector, recyclable weight 5.0 kg / 0.005 tons, impact 10.0 GSP | PASS |
| All five category multipliers and separate household totals, via temporary Java harness | PASS |
| Household registration with a fully piped input sequence | FAIL — `NoSuchElementException` |

The interactive workflow was driven one prompt at a time in a pseudo-terminal using fictional records. The piped-input failure was reproduced separately. The main class and household registration service both create a Scanner over standard input; their buffering can interfere with one another. Interactive input worked when supplied prompt by prompt.

These are targeted smoke checks, not a complete automated unit-test suite. The temporary harness, test inputs, compiler output and generated class files are not included in the portfolio release.

## Scope of preservation

The Java source and POM were not modified to address the warning or remaining limitations. The archive was checked to confirm all 11 original source/build-configuration files match the uploaded coursework byte for byte.
