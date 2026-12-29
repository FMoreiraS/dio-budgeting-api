# Budgeting: a finance management API, built with Java, Spring Boot and AI

## Overview

The project consists in a Rest API to record detailed information about financial
transactions, mainly for individuals. The purpose is to integrate AI features
without violating the domain.  
The API processes voice commands to create and query financial transactions.
Primary flow:

1. Client uploads an audio file.
2. Audio is transcribed into text.
3. The model selects an application tool/use case.
4. The use case persists or queries transaction data.
5. The final response is converted to audio.

## Tech stack

- Java 25
- Spring Boot 4.2.0
- Spring Web
- Spring Data JPA
- PostgreSQL 17
- Spring AI 2.0
- Qxotic Jinfer 2

## Core concepts

### DDD (Domain-Driven Design)

The project applies DDD so it has several layers:

- `src/main/java/dio/budgeting/domain`
  - Domain model and repository contract.
- `src/main/java/dio/budgeting/application`
  - Use cases used by both REST and AI tool calling.
- `src/main/java/dio/budgeting/infrastructure`
  - HTTP adapters, JPA adapters, and integration glue.

### AI integration

- `application.properties` with configuration for models.
- Speech-to-text (STT)
  - `TranscriptionModel` interface for audio transcription.
- Tool calling
  - Methods annotated with `@Tool` expose features to the models.
  - `ChatClient` receives _tools_ (classes with those annotated methods) to
    work with.
- Text-to-speech (TTS)
  - `TextToSpeechModel` produces MP3 output from final response.

## How to Run

Notice that Jinfer runs models _locally_, so it is needed to _download the models_
at the first run. Run the application and tests with these gradle commands:

```bash
./gradlew bootRun
./gradlew test
```
