# Mini Online Judge – Code Execution Platform

A full-stack Java & Spring Boot code execution platform that compiles, runs, and evaluates user-submitted Java code against dynamic test cases stored in MySQL, with AI-powered compilation error explanations via the Google Gemini API.

## Tech Stack
- **Backend:** Core Java, Spring Boot, RESTful APIs, Spring Data JPA, Hibernate, ProcessBuilder
- **Database:** MySQL
- **AI Integration:** Google Gemini API
- **Frontend:** HTML, CSS, JavaScript
- **Build & Tools:** Maven, Git, Postman

## Key Features
- Multi-threaded `ProcessBuilder` execution engine with strict timeout handling
- Dynamic test-case fetching and verdict evaluation (`ACCEPTED`, `WRONG_ANSWER`, `COMPILATION_ERROR`, `TIME_LIMIT_EXCEEDED`) via MySQL & Spring Data JPA
- Integrated Google Gemini API to explain Java compilation errors and suggest debugging hints
