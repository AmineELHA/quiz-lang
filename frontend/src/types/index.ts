export interface User {
  id: number;
  username: string;
  email: string;
  chosenLanguage: string;
  currentLevel: string | null;
  hasTakenPlacement: boolean;
}

export interface AuthResponse {
  token: string;
  type: string;
  id: number;
  username: string;
  email: string;
  chosenLanguage: string;
  currentLevel: string | null;
  hasTakenPlacement: boolean;
}

export interface RegisterRequest {
  username: string;
  email: string;
  password: string;
  chosenLanguage: string;
}

export interface LoginRequest {
  usernameOrEmail: string;
  password: string;
}

export interface Quiz {
  id: number;
  title: string;
  description: string;
  language: string;
  quizType: string;
  totalQuestions: number;
  questions: Question[];
}

export interface Question {
  id: number;
  questionText: string;
  difficulty: string;
  category: string;
  points: number;
  choices: Choice[];
}

export interface Choice {
  id: number;
  choiceText: string;
  choiceOrder: number;
}

export interface QuizSubmission {
  quizId: number;
  answers: Answer[];
}

export interface Answer {
  questionId: number;
  selectedChoiceId: number;
}

export interface QuizResult {
  attemptId: number;
  quizId: number;
  quizTitle: string;
  score: number;
  totalQuestions: number;
  correctAnswers: number;
  percentage: number;
  achievedLevel: string;
  completedAt: string;
}

export interface UserLanguage {
  id: number;
  language: string;
  currentLevel: string | null;
  hasTakenPlacement: boolean;
  addedAt: string;
  lastQuizAt: string | null;
}

export interface AddLanguageRequest {
  language: string;
}
