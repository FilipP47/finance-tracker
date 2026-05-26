# Finance Tracker

Profesjonalna aplikacja typu **Cash-Flow Tracker** służąca do kompleksowego zarządzania budżetem domowym, monitorowania transakcji oraz zaawansowanej wizualizacji danych finansowych w czasie rzeczywistym.

Projekt został w pełni skonteneryzowany przy użyciu narzędzia **Docker**, co pozwala na błyskawiczne uruchomienie całego ekosystemu (baza danych, aplikacja backendowa oraz serwer frontendowy) za pomocą jednej komendy.

---
## Główny Panel (Dashboard)
![Dashboard](assets/dashboard_1.png)
![Dashboard](assets/dashboard_2.png)
---

##  Architektura i Technologie (Tech Stack)

### **Frontend**
**React.js (Vite)**, **Tailwind CSS**, **Recharts**

### **Backend**
- **Java 17 & Spring Boot**, **Spring Data JPA & Hibernate**, **Lombok**

### **Baza danych & Infrastruktura**
- **PostgreSQL 15**, **Docker & Docker Compose**

---

## Instrukcja Uruchomienia (Quick Start)

### Wymagania Wstępne:
Na komputerze docelowym zainstalowany musi być **Docker** oraz **Docker Compose**.

### Krok po kroku:

1. **Sklonuj repozytorium projektu:**
   ```bash
   git clone https://github.com/twoj-username/finance-tracker.git
   cd finance-tracker
   ```

2. **Uruchom kompletne środowisko:**
   Będąc w katalogu głównym projektu (tam, gdzie znajduje się plik `docker-compose.yml`), wykonaj komendę:
   ```bash
   docker-compose up --build
   ```

3. **Uzyskaj dostęp do uruchomionych usług:**
    - **Aplikacja kliencka (Frontend):** [http://localhost:5173](http://localhost:5173)
    - **Serwer API (Backend):** [http://localhost:8080/api/transactions](http://localhost:8080/api/transactions)
    - **Baza danych (PostgreSQL):** Nasłuchuje na porcie `5432` (użytkownik: `postgres`, hasło: `postgres`, nazwa bazy: `financedb`).

---

## Dokumentacja REST API

| Metoda HTTP | Punkt Końcowy (Endpoint) | Opis Operacji | Warstwa Transakcyjna |
| :--- | :--- | :--- | :--- |
| **GET** | `/api/transactions` | Pobiera listę wszystkich transakcji | `@Transactional(readOnly = true)` |
| **GET** | `/api/transactions/{id}` | Pobiera szczegółowe dane jednej transakcji | `@Transactional(readOnly = true)` |
| **POST** | `/api/transactions` | Tworzy nową transakcję w bazie danych | `@Transactional` (Write) |
| **PUT** | `/api/transactions/{id}` | Aktualizuje dane istniejącej transakcji | `@Transactional` (Write) |
| **DELETE** | `/api/transactions/{id}` | Bezpowrotnie usuwa transakcję z systemu | `@Transactional` (Write) |
