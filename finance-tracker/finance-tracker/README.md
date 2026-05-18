# AI-Powered Personal Finance Tracker

## Project Overview
This project is a full-stack personal finance tracker developed using Spring Boot, MySQL, HTML, CSS, and JavaScript. The application allows users to manage financial transactions, analyze spending patterns, and generate AI-powered financial insights using the Gemini API.

---

## Features
- Add transactions
- View transaction history
- Update transactions
- Delete transactions
- Total spending analysis
- Category-wise spending summary
- AI-generated financial insights
- Interactive dashboard UI
- Spending visualization using charts

---

## Technologies Used
### Backend
- Java
- Spring Boot
- Spring Data JPA
- REST APIs

### Frontend
- HTML
- CSS
- JavaScript
- Chart.js

### Database
- MySQL

### AI Integration
- Google Gemini API

---

## Database Setup
Create a MySQL database named:

```sql
CREATE DATABASE finance_db;

Update database credentials in:
---src/main/resources/application.properties

Add your Gemini API key in:
---gemini.api.key=YOUR_API_KEY
---src/main/resources/application.properties