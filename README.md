# Create project structure
mkdir -p backend frontend


cat > backend/README.md << 'EOF'
# ZanExplore Backend

This is the backend service for the ZanExplore project built with Spring Boot.

## Technologies
- Java 21
- Spring Boot
- Spring Data JPA
- Spring Security
- MySQL/PostgreSQL
- Maven

## Project Structure

backend/
├── src/
│   ├── main/
│   └── test/
├── pom.xml
└── README.md

## Run the Project

./mvnw spring-boot:run

or

mvn spring-boot:run

## Build

./mvnw clean package

## API

Base URL:

http://localhost:8080/api

## Developers

Backend Developer
EOF


cat > frontend/README.md << 'EOF'
# ZanExplore Frontend

This is the frontend application for ZanExplore.

## Technologies

- React
- Vite
- HTML5
- CSS3
- JavaScript
- Axios

## Project Structure

frontend/
├── src/
├── public/
├── package.json
└── README.md

## Install

npm install

## Run

npm run dev

## Build

npm run build

## Backend API

http://localhost:8080/api

## Developers

Frontend Developer
EOF

# Commit and push
git add .
git commit -m "Add backend and frontend README files"
git push