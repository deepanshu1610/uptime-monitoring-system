# Uptime Monitoring System

A backend uptime monitoring system built using Spring Boot that automatically monitors website availability and response times.

## Features

* Add and manage websites for monitoring
* Automated health checks using Spring Scheduler
* Real-time response time measurement
* Monitoring log storage in MySQL
* REST APIs for monitoring data retrieval
* JSON-based backend architecture ready for frontend integration

## Tech Stack

* Java 17
* Spring Boot
* MySQL
* JPA
* Hibernate
* Maven
* Postman

## Project Architecture

Scheduler
↓
Website Repository
↓
HTTP Requests
↓
Monitoring Logs
↓
MySQL Database
↓
REST APIs

## API Endpoints

### Website APIs

POST /api/websites

GET /api/websites

GET /api/websites/{id}

DELETE /api/websites/{id}

### Monitoring APIs

GET /api/logs

## Learning Outcomes

* Spring Boot Development
* REST API Design
* JPA & Hibernate
* MySQL Integration
* Scheduled Background Jobs
* HTTP Client Integration
* Exception Handling
* Layered Architecture
