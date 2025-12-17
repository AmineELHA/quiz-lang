# Language Quiz & Level Assessment App - Setup Guide

## Overview

This is a full-stack language learning assessment application built with:
- **Backend**: Java Spring Boot, Spring Security, JPA, PostgreSQL
- **Frontend**: React, TypeScript, Vite, Tailwind CSS, shadcn/ui
- **Authentication**: JWT-based authentication
- **Database**: PostgreSQL

## Prerequisites

Before you begin, ensure you have the following installed:
- **Java 17** or higher
- **Maven 3.6+**
- **Node.js 18+** and npm
- **PostgreSQL 14+**

## Quick Start

### 1. Database Setup

First, create the PostgreSQL database:

```bash
# Log into PostgreSQL
psql -U postgres

# Create database
CREATE DATABASE quiz_lang_db;

# Exit psql
\q
```

Update the database credentials in `backend/src/main/resources/application.properties` if needed:

```properties
spring.datasource.url=jdbc:postgresql://localhost:5432/quiz_lang_db
spring.datasource.username=postgres
spring.datasource.password=postgres
```

### 2. Backend Setup

```bash
# Navigate to backend directory
cd backend

# Build the project
mvn clean install

# Run the application
mvn spring-boot:run
```

The backend API will be available at `http://localhost:8080/api`

### 3. Load Sample Quiz Data

After the backend starts and creates the database tables, you can load sample quiz data:

```bash
# Connect to your database
psql -U postgres -d quiz_lang_db

# Run the sample data script
\i backend/src/main/resources/sample-data.sql
```

Or manually execute the SQL commands from `backend/src/main/resources/sample-data.sql`

### 4. Frontend Setup

In a new terminal:

```bash
# Navigate to frontend directory
cd frontend

# Install dependencies
npm install

# Start the development server
npm run dev
```

The frontend will be available at `http://localhost:5173`

## Usage

### 1. Register a New Account

1. Open `http://localhost:5173` in your browser
2. Click "Sign up" or navigate to the registration page
3. Fill in:
   - Username (min 3 characters)
   - Email address
   - Language to learn (English, French, Spanish, etc.)
   - Password (min 6 characters)
4. Click "Sign Up"

### 2. Take the Placement Quiz

After registration, you'll be redirected to take the placement quiz:
- Answer all 20 questions
- Questions cover Vocabulary, Grammar, and Reading Comprehension
- Difficulty levels: Easy (A1/A2), Medium (B1/B2), Hard (C1)

### 3. View Your Results

After completing the quiz:
- Your language level will be determined based on your score:
  - **A1**: 0-20% (Beginner)
  - **A2**: 21-40% (Elementary)
  - **B1**: 41-60% (Intermediate)
  - **B2**: 61-80% (Upper Intermediate)
  - **C1**: 81-100% (Advanced)
- View your dashboard to see:
  - Current language level
  - Quiz history
  - Performance statistics

### 4. Retake Quizzes

You can retake the placement quiz or practice quizzes anytime from the dashboard.

## API Endpoints

### Authentication

- `POST /api/auth/register` - Register new user
- `POST /api/auth/login` - Login user

### Quiz

- `GET /api/quiz/placement?language={language}` - Get placement quiz
- `POST /api/quiz/submit` - Submit quiz answers
- `GET /api/quiz/history` - Get user's quiz history

## Project Structure

```
quiz_lang/
├── backend/
│   ├── src/main/java/com/quizlang/backend/
│   │   ├── config/           # Security and app configuration
│   │   ├── controller/       # REST API controllers
│   │   ├── dto/              # Data Transfer Objects
│   │   ├── entity/           # JPA entities
│   │   ├── repository/       # JPA repositories
│   │   ├── security/         # JWT and authentication
│   │   └── service/          # Business logic
│   └── src/main/resources/
│       ├── application.properties
│       └── sample-data.sql
├── frontend/
│   ├── src/
│   │   ├── components/       # Reusable UI components
│   │   ├── contexts/         # React contexts (Auth)
│   │   ├── lib/              # Utility functions
│   │   ├── pages/            # Page components
│   │   ├── services/         # API service layer
│   │   └── types/            # TypeScript type definitions
│   └── index.css             # Global styles with Tailwind
└── README.md
```

## Database Schema

### Tables

1. **users** - User accounts
   - id, username, email, password (hashed), chosen_language
   - current_level, has_taken_placement, created_at, updated_at

2. **quizzes** - Quiz metadata
   - id, title, description, language, quiz_type, total_questions

3. **questions** - Quiz questions
   - id, quiz_id, question_text, difficulty, category, points

4. **choices** - Multiple choice options
   - id, question_id, choice_text, is_correct, choice_order

5. **quiz_attempts** - User quiz submissions
   - id, user_id, quiz_id, score, total_questions, correct_answers
   - percentage, achieved_level, started_at, completed_at

6. **user_answers** - Individual question responses
   - id, quiz_attempt_id, question_id, selected_choice_id
   - is_correct, answered_at

## Security Features

- **Password Hashing**: BCrypt encryption
- **JWT Authentication**: Secure token-based auth
- **Protected Routes**: Frontend and backend route protection
- **CORS Configuration**: Configured for local development

## Development

### Backend Development

```bash
cd backend
mvn spring-boot:run
```

Hot reload is enabled by default with Spring Boot DevTools.

### Frontend Development

```bash
cd frontend
npm run dev
```

Vite provides instant hot module replacement (HMR).

### Building for Production

**Backend:**
```bash
cd backend
mvn clean package
java -jar target/quiz-lang-backend-1.0.0.jar
```

**Frontend:**
```bash
cd frontend
npm run build
npm run preview
```

## Troubleshooting

### Database Connection Issues

If you get database connection errors:
1. Ensure PostgreSQL is running: `pg_ctl status`
2. Verify credentials in `application.properties`
3. Check that the database exists: `psql -U postgres -l`

### CORS Issues

If you experience CORS errors:
1. Ensure frontend URL is in backend CORS configuration
2. Check `SecurityConfig.java` corsConfigurationSource method

### Port Conflicts

- Backend default port: 8080
- Frontend default port: 5173

Change ports if needed:
- Backend: Update `server.port` in `application.properties`
- Frontend: Update `vite.config.ts`

## Features

- User authentication with JWT
- Secure password storage (BCrypt)
- Placement quiz with 20 questions
- Multiple difficulty levels
- Automatic level calculation (CEFR: A1-C1)
- Quiz history tracking
- Progress visualization
- Responsive design
- Modern UI with shadcn/ui

## Future Enhancements

- Add more languages
- Practice quizzes by level
- Detailed answer explanations
- Progress charts and analytics
- Timed quizzes
- Mobile app version
- Social features (leaderboards, sharing)

## License

MIT

## Support

For issues or questions, please open an issue on GitHub.
