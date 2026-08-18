# CLAUDE.md

This file provides guidance to Claude Code (claude.ai/code) when working with code in this repository.

## Project overview

`users` is a Spring Boot 4.0.7 service (Java 25, Gradle) belonging to the `dealoura` group of projects. It is currently a freshly scaffolded skeleton (Spring Initializr output) with no domain code yet — `UsersApplication` is the only class, and `application.yaml` only sets `spring.application.name: dealoura`.

## Commands

Use the Gradle wrapper (`./gradlew`), not a system-installed Gradle.

- Build: `./gradlew build`
- Run the app: `./gradlew bootRun`
- Run all tests: `./gradlew test`
- Run a single test class: `./gradlew test --tests "com.dealoura.users.UsersApplicationTests"`
- Run a single test method: `./gradlew test --tests "com.dealoura.users.UsersApplicationTests.contextLoads"`

## Stack and architecture

- **Spring Boot 4.0.7** on **Java 25** (toolchain-enforced via `build.gradle`).
- **Web**: `spring-boot-starter-webmvc` (Spring MVC, servlet-based).
- **Persistence**: `spring-boot-starter-data-jpa` + PostgreSQL driver (`runtimeOnly 'org.postgresql:postgresql'`). No datasource is configured yet in `application.yaml`.
- **Migrations**: `spring-boot-starter-flyway` with `flyway-database-postgresql`. Flyway migrations should live under `src/main/resources/db/migration` (standard default location) once schema work begins — that directory does not exist yet.
- **Validation**: `spring-boot-starter-validation` (Jakarta Bean Validation).
- **Lombok**: available as `compileOnly`/`annotationProcessor` for both main and test source sets — use it for boilerplate (getters/setters/builders) rather than hand-writing them.
- **Testing**: JUnit 5 via `spring-boot-starter-*-test` starters (webmvc-test, data-jpa-test, flyway-test, validation-test), run through the JUnit Platform (`useJUnitPlatform()` is set in `build.gradle`).

Base package: `com.dealoura.users`. Follow this package root for any new classes (e.g. `com.dealoura.users.user`, `com.dealoura.users.config`, etc.) rather than introducing a different root package.

There is no README.md, Cursor rules, or Copilot instructions file in this repository to cross-reference.

## Git commit messages

Do not add a `Co-Authored-By: Claude ...` (or similar AI-attribution) trailer to commits in this repository.
