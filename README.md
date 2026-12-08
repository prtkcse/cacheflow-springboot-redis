# CacheFlow – Spring Boot Caching & Redis Performance Optimization

## Overview

CacheFlow is a Spring Boot application demonstrating caching strategies using Spring Cache and Redis.

The application implements a Product Catalog Management System where users can retrieve product information, browse product categories, create products, update product details and deactivate products.

The primary objective is to reduce unnecessary database queries and improve application response times using Redis-backed caching.

## Key Features

### 1. Spring Cache Abstraction

Demonstrates:

- `@EnableCaching`
- `@Cacheable`
- `@CachePut`
- `@CacheEvict`
- `@Caching`
- Custom cache keys
- Conditional caching

### 2. Redis Integration

- Redis-backed distributed caching.
- JSON serialization and deserialization.
- Custom Redis CacheManager configuration.
- Individual cache TTL configuration.
- Cache key prefixes.
- Cache statistics.
- Transaction-aware cache mutations.

### 3. Cache Invalidation

Implements cache invalidation when products are created, updated or deactivated.

### 4. Performance Comparison

Provides cached and uncached product retrieval endpoints to compare database-backed requests with Redis-backed requests.

### 5. Database Management

- MySQL persistence.
- Spring Data JPA.
- Flyway database migrations.
- Hibernate schema validation.

## Architecture

```text
                  REST API
                     |
                     v
               ProductController
                     |
                     v
                ProductService
                     |
                     v
              Spring Cache Proxy
                     |
                     v
                Redis Cache
                  /      \
             Cache Hit   Cache Miss
                 |          |
                 |          v
                 |     ProductRepository
                 |          |
                 |          v
                 |         MySQL
                 |          |
                 |     Cache Population
                 |          |
                 +----------+
                     |
                     v
               ProductResponse
```

## Cache Configuration

| Cache | TTL | Purpose |
|---|---|---|
| productById | 10 minutes | Individual product information |
| activeProducts | 2 minutes | Complete active product catalog |
| productsByCategory | 5 minutes | Category-specific product listings |

## Cache Management Strategy

| Operation | Cache Behavior |
|---|---|
| Create product | Evict catalog and category caches |
| Retrieve product | Read or populate cache |
| Update product | Update individual cache and evict catalog caches |
| Delete product | Evict individual product and catalog caches |

## Technology Stack

- Java 21
- Spring Boot 3.5.7
- Spring Cache
- Spring Data Redis
- Redis 7.x
- Spring Data JPA
- MySQL 8.x
- Flyway
- Spring Boot Actuator
- Maven

## REST API Endpoints

| Method | Endpoint | Description |
|---|---|---|
| POST | /api/products | Create product |
| GET | /api/products | Retrieve all active products |
| GET | /api/products/{id} | Retrieve cached product |
| GET | /api/products/category/{category} | Retrieve cached category products |
| PUT | /api/products/{id} | Update product |
| DELETE | /api/products/{id} | Deactivate product |
| GET | /api/products/uncached/{id} | Retrieve product without caching |

## Monitoring Endpoints

| Endpoint | Description |
|---|---|
| /actuator/health | Application and Redis health |
| /actuator/caches | Registered cache information |
| /actuator/metrics | Available application metrics |

## Running the Application

### Prerequisites

- Java 21
- Maven 3.9+
- MySQL 8.x
- Redis 7.x or a compatible Redis server

### Database Setup

```sql
CREATE DATABASE cacheflow_db;
```

Configure MySQL credentials in `application.properties`.

### Redis Setup

Start your local Redis server and verify connectivity:

```bash
redis-cli ping
```

Expected response:

```text
PONG
```

### Build

```bash
mvn clean install
```

### Run

```bash
mvn spring-boot:run
```

Flyway automatically executes database migrations during startup.

## Performance Testing

CacheFlow includes two endpoints for performance comparison:

- `/api/products/{id}` – Redis-backed cached retrieval.
- `/api/products/uncached/{id}` – Direct database retrieval.

Repeated requests can be measured to observe the impact of caching.

## Design Principles Demonstrated

- Separation of concerns.
- Spring Cache abstraction.
- Redis integration.
- Cache-aside pattern.
- Cache invalidation.
- TTL-based expiration.
- JSON cache serialization.
- Transaction-aware cache mutations.
- Performance optimization.
- Database query optimization.

## Important Spring Caching Considerations

- Spring annotation-driven caching uses proxies.
- Self-invocation bypasses the caching proxy.
- TTL does not replace explicit cache invalidation.
- Redis and MySQL do not share an atomic transaction.
- Cache stampede and stale data must be considered in high-throughput applications.
- Shared Redis caching helps maintain a common cache across application instances.

## SonarCloud Integration

SonarCloud Project Link : https://sonarcloud.io/project/overview?id=prtkcse_cacheflow-springboot-redis

SonarCloud Project Screenshot :

<img width="845" height="493" alt="image" src="https://github.com/user-attachments/assets/ac4c8d26-29a3-4210-9273-4d231661837d" />


