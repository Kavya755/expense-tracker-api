# Expense Tracker REST API
**Live demo:** **Live demo:** https://expense-tracker-api-99ym.onrender.com

(Free hosting: the first load can take about a minute, and demo data may reset on restart.)


A Spring Boot REST API to track personal expenses, see category-wise spending, and get an alert when spending reaches 80% of a set limit.

This is version 2 of my Credit Card Expense Tracker. Version 1 was a Core Java console app. This version is rebuilt as a REST API with a database.

## Tech Stack

- Java 21
- Spring Boot 4 (Spring Web, Spring Data JPA)
- H2 database (file based)
- Maven
- Tested with Postman

## Features

- Add, view and delete transactions
- Total amount spent
- Category-wise spending report
- Set a spending limit and get an alert at 80% and when exceeded
- Data is saved in a database, so it stays after restart
- - Input validation with clear error messages (400 Bad Request)

## API Endpoints

| Method | Endpoint | What it does |
|--------|----------|--------------|
| POST | `/transactions` | Add a new transaction |
| GET | `/transactions` | Get all transactions |
| DELETE | `/transactions/{id}` | Delete a transaction by id |
| GET | `/transactions/total` | Total amount spent |
| GET | `/transactions/report` | Spending per category |
| PUT | `/transactions/limit?amount=5000` | Set the spending limit |
| GET | `/transactions/alert` | Check limit status (OK / WARNING / LIMIT EXCEEDED) |

### Sample request body (POST /transactions)

```json
{
  "description": "Swiggy dinner",
  "amount": 450.50,
  "category": "Food",
  "date": "2026-12-09"
}
```

## Project Structure

```
controller/   -> API endpoints (ExpenseController)
service/      -> business logic (ExpenseService)
repository/   -> database access (TransactionRepository)
model/        -> data class (Transaction)
exception/    -> error handling (GlobalExceptionHandler)
```

## How to Run

1. Clone the repo:
   `git clone https://github.com/Kavya755/expense-tracker-api.git`
2. Open it in IntelliJ IDEA (Java 21 required)
3. Run the main application class
4. The API starts at `http://localhost:8080`

## Author

Kavya M
[LinkedIn](https://linkedin.com/in/kavya-m-0169b3283/) | [GitHub](https://github.com/Kavya755)