# Distributed Job Queue

A distributed job queue built with **Java, Spring Boot, RabbitMQ, and PostgreSQL** for reliable asynchronous background job processing. The system decouples job producers from workers using RabbitMQ, persists job state in PostgreSQL, supports concurrent job execution, automatic retries for transient failures, heartbeat-based worker monitoring, and Dead Letter Queue (DLQ) handling for permanently failed jobs.


## Features

* REST APIs for job submission, retrieval, and cancellation.
* Asynchronous job processing using RabbitMQ.
* Persistent job lifecycle management using PostgreSQL and Spring Data JPA.
* Heartbeat-based worker monitoring.
* Dead Letter Queue (DLQ) for jobs that exceed the maximum retry limit.


## Tech Stack

* Java
* Spring Boot
* Spring Data JPA
* Hibernate
* PostgreSQL
* RabbitMQ

