# Urban Crisis Management - Starter

This repository contains a starter scaffold for the Urban Crisis Management Web Application.

Components:
- Java Spring Boot backend (Maven)
- Static frontend served by Spring (HTML/JS)
- Python FastAPI AI verification microservice

Quick run (Windows, bash):

1. Backend (Java, requires JDK 17+ and Maven):
   mvn -f backend/pom.xml spring-boot:run

2. AI microservice (Python 3.8+):
   cd ai_service
   python -m venv .venv
   source .venv/bin/activate
   pip install -r requirements.txt
   uvicorn main:app --reload --port 8001
