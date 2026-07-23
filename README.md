# Trend Tracker

Trend Tracker is a full-stack application that monitors emerging topics from news sources, analyzes sentiment, tracks trend changes over time, and generates market-style signals.

The application collects RSS articles, extracts trending keywords, analyzes sentiment using Hugging Face models, aggregates trends into historical snapshots, and visualizes trend movement through an interactive dashboard.

---

## Features

- RSS news ingestion pipeline
- Scheduled article collection
- Duplicate article detection
- Keyword extraction with stop-word filtering
- Sentiment analysis using Hugging Face models
- Trend ranking and aggregation
- Trend velocity calculation
- Trend anomaly detection
- Market-style signal generation
- Interactive trend timeline visualization

---

## How It Works

```
RSS Sources
     |
     v
Article Collection
     |
     v
Keyword Extraction + Sentiment Analysis
     |
     v
Trend Aggregation
     |
     v
Trend Snapshots
     |
     v
Dashboard Visualization
```

For each ingestion cycle:

1. New articles are collected from RSS sources.
2. Previously processed articles are skipped.
3. Keywords and sentiment scores are extracted.
4. Results are grouped by keyword.
5. A trend snapshot is created for each topic.

Each trend snapshot stores:

- `mentionCount`: number of articles containing the keyword
- `sentiment`: average sentiment score across analyzed articles

---

## Tech Stack

### Backend

- Java 21
- Spring Boot
- Spring Data JPA
- PostgreSQL
- Maven
- Hugging Face API

### Frontend

- React
- Vite
- Axios
- Recharts

---

# Setup

## Backend

### Requirements

- Java 21
- PostgreSQL

Create a PostgreSQL database for the application.

Copy `.env.example` to `.env` and configure your environment variables:

```env
DATABASE_URL=your_database_url
DATABASE_USERNAME=your_database_username
DATABASE_PASSWORD=your_database_password

HUGGINGFACE_API_KEY=your_huggingface_api_key

FRONTEND_URL=your_frontend_url
```

Run the backend:

```bash
cd backend
./mvnw spring-boot:run
```

---

## Frontend

### Requirements

- Node.js
- npm

Copy `.env.example` to `.env`:

```env
VITE_API_URL=your_backend_api_url
```

Install dependencies:

```bash
cd frontend
npm install
```

Run the frontend:

```bash
npm run dev
```

---

# API Endpoints

Base path:

```
/api/trends
```

## Trends

| Method | Endpoint | Description |
|---|---|---|
| GET | `/` | Retrieve ranked trending topics |
| POST | `/` | Create a trend |

---

## Articles

| Method | Endpoint | Description |
|---|---|---|
| GET | `/articles` | Retrieve stored articles |

---

## Trend Analysis

| Method | Endpoint | Description |
|---|---|---|
| GET | `/{keyword}/timeline` | Retrieve historical trend snapshots |
| GET | `/{keyword}/signal` | Generate a market-style signal |

---

## Ingestion

| Method | Endpoint | Description |
|---|---|---|
| POST | `/ingest` | Run article ingestion and trend analysis |

---

# Testing

Run backend tests:

```bash
./mvnw test
```

Tests cover:

- Keyword extraction
- Trend analysis
- Sentiment analysis
- Velocity calculation
- Anomaly detection
- Signal generation
- Spring application loading

---

# Dashboard

The frontend dashboard provides:

- Ranked trending topics
- Trend timeline visualization
- Mention count tracking
- Sentiment tracking
- Generated market signals

---

# Future Improvements

- Additional news sources
- Social media ingestion
- Real-time event streaming
- User watchlists
- More advanced NLP techniques
- Improved trend forecasting models

---

# License

This project is for educational and portfolio purposes.