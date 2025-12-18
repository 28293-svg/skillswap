# SkillSwap - Peer-to-Peer Skill Bartering Platform

## 🚀 Quick Start
1. Clone repository
2. Run: `docker-compose up --build`
3. Open: http://localhost:3000

## 📋 Features
- User registration with skills
- Trade proposals between users
- Fairness evaluation using Strategy Pattern
- Real-time trade status updates

## 🏗️ Architecture
- **Backend**: Java Spring Boot
- **Frontend**: React
- **Database**: H2 (dev), PostgreSQL (prod)
- **Design Pattern**: Strategy Pattern for trade equity calculation

## 🔧 API Endpoints
- `POST /api/users` - Register user
- `GET /api/users` - List all users
- `POST /api/trades` - Propose trade
- `GET /api/trades/evaluate` - Evaluate trade fairness

## 🐳 Docker
```bash
docker-compose up --build