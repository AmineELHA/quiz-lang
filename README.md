# Language Quiz & Level Assessment App

A full-stack application for language learning assessment with placement quizzes and progress tracking.

## Features

- 🔐 **User Authentication** - Secure register/login with JWT and password hashing
- 🌍 **Multi-Language Support** - Add and manage multiple languages from a dropdown selector
- 📝 **Placement Quizzes** - Determine proficiency level for each language independently
- 📊 **Level Classification** - A1 to C1 levels based on CEFR standards
- 📈 **Progress Tracking** - Individual dashboard for each language with statistics
- 📚 **Quiz History** - Track all quiz attempts and retake functionality
- 🎯 **Language-Specific Quizzes** - Pre-loaded quiz data for English, Spanish, French, and German
- 💾 **User Language Management** - Add, remove, and track progress for multiple languages simultaneously

## Tech Stack

### Backend
- Java 17+
- Spring Boot 3.x
- Spring Security (JWT Authentication)
- Spring Data JPA
- PostgreSQL
- Maven

### Frontend
- React 18
- Vite
- TypeScript
- Tailwind CSS
- shadcn/ui
- React Router
- Axios

## Project Structure

```
quiz_lang/
├── backend/          # Spring Boot application
└── frontend/         # React application
```

## Getting Started

### Prerequisites
- Java 17 or higher
- Node.js 18+ and npm
- PostgreSQL 14+
- Maven

### Database Setup

1. Create a PostgreSQL database:
```sql
CREATE DATABASE quiz_lang_db;
```

2. Configure application properties:
```bash
# Copy the example file
cp backend/src/main/resources/application.properties.example backend/src/main/resources/application.properties

# Update with your credentials:
# - spring.datasource.password=YOUR_PASSWORD
# - jwt.secret=YOUR_SECRET_KEY
```

3. (Optional) Load sample quiz data:
```bash
# The application will auto-create tables on first run
# Sample quiz data for English, Spanish, French, and German is already in the database
```

### Backend Setup

```bash
cd backend
mvn clean install
mvn spring-boot:run
```

The backend API will run on `http://localhost:8080`

### Frontend Setup

```bash
cd frontend
npm install
npm run dev
```

The frontend will run on `http://localhost:5173`

## API Endpoints

### Authentication
- POST `/api/auth/register` - Register new user
- POST `/api/auth/login` - Login user

### Quiz
- GET `/api/quizzes/placement?language={language}` - Get placement quiz for specific language
- POST `/api/quizzes/submit` - Submit quiz answers
- GET `/api/quizzes/history` - Get user's quiz history

### User Languages
- GET `/api/user/languages` - Get all user's languages
- POST `/api/user/languages` - Add a new language
- DELETE `/api/user/languages/{id}` - Remove a language

### User
- GET `/api/user/profile` - Get user profile
- GET `/api/user/dashboard` - Get dashboard data

## Database Schema

### Tables
- `users` - User accounts with authentication details
- `user_languages` - Tracks user's languages with levels and placement status
- `quizzes` - Quiz metadata for different languages
- `questions` - Quiz questions with difficulty levels (EASY, MEDIUM, HARD)
- `choices` - Multiple choice options for each question
- `quiz_attempts` - User quiz attempt records
- `user_answers` - Individual question responses

## Level Classification

| Score Range | Level | Description |
|------------|-------|-------------|
| 0-20%      | A1    | Beginner    |
| 21-40%     | A2    | Elementary  |
| 41-60%     | B1    | Intermediate|
| 61-80%     | B2    | Upper Intermediate |
| 81-100%    | C1    | Advanced    |

## Available Languages

Currently, the application includes quiz data for:
- 🇬🇧 **English** - 20 questions
- 🇪🇸 **Spanish** - 15 questions  
- 🇫🇷 **French** - 15 questions
- 🇩🇪 **German** - 15 questions

Additional languages can be added via the dropdown (Italian, Portuguese, Chinese, Japanese, Korean, Arabic, Russian, Dutch), but quiz data needs to be created for them.

## Contributing

Contributions are welcome! If you'd like to add quiz data for additional languages:

1. Fork the repository
2. Add questions to the database following the existing schema
3. Submit a pull request with your changes

## License

MIT
