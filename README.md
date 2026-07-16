# Conference Management System

Spring Boot MVC application for conference administration, speaker assignments, and participant registration.

## Features

- Role-based access for administrators, event managers, speakers, and participants
- Conference and talk creation with room, track, and speaker assignments
- Participant registration and talk enrollment
- Speaker profiles and assigned-talk views

## Stack

Java 25, Spring Boot 4.1, Spring MVC, Thymeleaf, Spring Security, Spring Data JPA, H2, Gradle, JUnit 5.

## Run

```bash
./gradlew bootRun
```

Open [http://localhost:8080](http://localhost:8080).

Demo accounts:

| Role | Username | Password |
| --- | --- | --- |
| Administrator | `admin1` | `password1` |
| Event manager | `event_manager1` | `password1` |
| Speaker | `speaker1` | `password1` |
| Participant | `participant1` | `password1` |

The H2 database and demo data are recreated on every start.

## Tests

```bash
./gradlew test
```
