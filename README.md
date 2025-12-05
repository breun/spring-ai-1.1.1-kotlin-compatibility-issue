# Reproducer for Kotlin compatibility issue with Spring AI 1.1.1

Running `./mvnw verify` results in this error:

     (-1, -1) Module was compiled with an incompatible version of Kotlin. The binary version of its metadata is 2.2.0, expected version is 1.9.0.

Downgrading Spring AI to version 1.1.0 shows this version doesn't have the issue.

It looks like https://github.com/spring-projects/spring-ai/commit/62b32902bb742561287a3112a6a396e012626c92 broke compatibility with Spring Boot 3.5's Kotlin version (1.9.25).