# Docker Setup Guide for Hospital Management System

## Prerequisites
- Docker installed ([Download Docker Desktop](https://www.docker.com/products/docker-desktop))
- Docker Compose installed (comes with Docker Desktop)

## Quick Start

### 1. Using Environment Variables

Create a `.env` file in the root directory:
```bash
cp .env.example .env
```

Edit `.env` with your configuration:
```
DB_USERNAME=postgres
DB_PASSWORD=your_secure_password
DB_NAME=hospital_db
SPRING_PROFILE=prod
```

### 2. Build and Run

**Option A: Using Docker Compose (Recommended)**
```bash
# Build and start all services (PostgreSQL + App)
docker-compose up -d

# View logs
docker-compose logs -f app

# Stop services
docker-compose down

# Stop and remove volumes
docker-compose down -v
```

**Option B: Manual Docker Commands**
```bash
# Build the Docker image
docker build -t hospital-app:latest .

# Run PostgreSQL
docker run -d \
  --name hospital-db \
  -e POSTGRES_USER=postgres \
  -e POSTGRES_PASSWORD=password \
  -e POSTGRES_DB=hospital_db \
  -p 5432:5432 \
  postgres:15-alpine

# Run the application
docker run -d \
  --name hospital-app \
  -e DB_URL=jdbc:postgresql://hospital-db:5432/hospital_db \
  -e DB_USERNAME=postgres \
  -e DB_PASSWORD=password \
  -p 8080:8080 \
  --link hospital-db:postgres \
  hospital-app:latest
```

## Verification

### Check if services are running
```bash
docker-compose ps
```

### Access the application
- API: http://localhost:8080
- Database: localhost:5432

### View application logs
```bash
docker-compose logs -f app
```

### Check database connection
```bash
docker-compose exec postgres psql -U postgres -d hospital_db -c "SELECT 1;"
```

## Common Commands

| Command | Description |
|---------|-------------|
| `docker-compose up -d` | Start services in background |
| `docker-compose down` | Stop and remove containers |
| `docker-compose logs -f` | Stream logs |
| `docker-compose ps` | List running services |
| `docker-compose restart` | Restart all services |
| `docker image rm hospital-app:latest` | Remove app image |
| `docker volume rm hospitalmanagamentsystem_postgres_data` | Remove database volume |

## Troubleshooting

### App won't connect to database
- Ensure PostgreSQL container is running: `docker-compose logs postgres`
- Check network connectivity: `docker-compose exec app ping postgres`

### Port already in use
- Change ports in `docker-compose.yaml`:
  - App: `8080:8080` → `8081:8080`
  - Database: `5432:5432` → `5433:5432`

### Rebuild image after code changes
```bash
docker-compose up -d --build
```

### Clean everything
```bash
docker-compose down -v
docker image rm hospital-app:latest
```

## Production Deployment Tips

1. Use strong passwords in `.env`
2. Consider reverse proxy (nginx)
3. Add SSL/TLS certificates
4. Use managed database services (AWS RDS, Azure Database)
5. Set appropriate resource limits in docker-compose.yaml
6. Enable logging and monitoring
