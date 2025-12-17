import axios from 'axios';
import type { AuthResponse, LoginRequest, RegisterRequest, Quiz, QuizSubmission, QuizResult, UserLanguage, AddLanguageRequest } from '../types';

const API_BASE_URL = 'http://localhost:8080/api';

const api = axios.create({
  baseURL: API_BASE_URL,
  headers: {
    'Content-Type': 'application/json',
  },
});

// Add token to requests if available
api.interceptors.request.use((config) => {
  const token = localStorage.getItem('token');
  if (token) {
    config.headers.Authorization = `Bearer ${token}`;
  }
  return config;
});

// Auth API
export const authAPI = {
  register: async (data: RegisterRequest): Promise<AuthResponse> => {
    const response = await api.post('/auth/register', data);
    return response.data;
  },

  login: async (data: LoginRequest): Promise<AuthResponse> => {
    const response = await api.post('/auth/login', data);
    return response.data;
  },
};

// Quiz API
export const quizAPI = {
  getPlacementQuiz: async (language: string): Promise<Quiz> => {
    const response = await api.get(`/quiz/placement?language=${language}`);
    return response.data;
  },

  submitQuiz: async (data: QuizSubmission): Promise<QuizResult> => {
    const response = await api.post('/quiz/submit', data);
    return response.data;
  },

  getQuizHistory: async (): Promise<QuizResult[]> => {
    const response = await api.get('/quiz/history');
    return response.data;
  },
};

// User Language API
export const userLanguageAPI = {
  getUserLanguages: async (): Promise<UserLanguage[]> => {
    const response = await api.get('/user/languages');
    return response.data;
  },

  addLanguage: async (data: AddLanguageRequest): Promise<UserLanguage> => {
    const response = await api.post('/user/languages', data);
    return response.data;
  },

  removeLanguage: async (languageId: number): Promise<void> => {
    await api.delete(`/user/languages/${languageId}`);
  },
};

export default api;
