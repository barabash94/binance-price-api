# BinanceApi

## Description

BinanceApi is a Spring Boot application providing real-time cryptocurrency prices from Binance via REST API and
WebSocket.
It stores price data in a PostgreSQL database and uses Caffeine cache for efficient in-memory caching.
The application also supports scheduled persistence of cached prices to the database.

## Features

- Real-time price updates via Binance WebSocket
- REST API to get latest price for a symbol: `/api/price/{symbol}`
- Cached prices saved to database every 10 seconds
- Modular architecture: Controller, Service, Repository, WebSocket
- Docker-ready for easy deployment

## Tech Stack

- Java 17, Spring Boot 3
- Spring Data JPA, PostgreSQL
- H2 for tests
- Caffeine Cache
- Docker & Docker Compose

## Running Locally

1. Copy environment example:

```bash
cp .env.example .env
```

2. Run with Docker Compose:

```bash
   docker-compose up --build
```

3. Access API:

```bash
http://localhost:9095/api/price/BTC-USD

```

## Notes

* Add new crypto pairs in BinanceMapping enum
* WebSocket subscribes to BTC-USD, ETH-USD, SOL-USD