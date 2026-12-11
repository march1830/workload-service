# Workload Service

Microservice for tracking and aggregating trainer monthly workload hours in the [Gym CRM](https://github.com/march1830/gym-crm) system.

## Tech Stack

- Java 21, Spring Boot 3.2.5, Spring Cloud 2023.0.1
- Spring Data MongoDB
- ActiveMQ (JMS consumer on `workload.topic` + `ActiveMQ.DLQ` listener)
- Spring Security + JJWT
- Netflix Eureka client

## Endpoints

- `POST /api/v1/workload` — process a trainer workload update (`ADD` / `DELETE`)
- `GET /api/v1/workload/{username}` — retrieve aggregated yearly/monthly workload summary for a trainer

## Running

See the `docker-compose.yml` setup in [gym-crm](https://github.com/march1830/gym-crm) to run the full stack together, or build locally with:

```bash
./mvnw clean package
```
