import React, { useEffect, useState } from 'react';
import { useNavigate } from 'react-router-dom';
import { useAuth } from '../contexts/AuthContext';
import { quizAPI, userLanguageAPI } from '../services/api';
import { Button } from '../components/ui/button';
import { Card, CardContent, CardDescription, CardHeader, CardTitle } from '../components/ui/card';
import { LanguageCard, AddLanguageForm } from '../components/LanguageManager';
import type { QuizResult, UserLanguage } from '../types';

export default function DashboardPage() {
  const { user, logout } = useAuth();
  const [history, setHistory] = useState<QuizResult[]>([]);
  const [userLanguages, setUserLanguages] = useState<UserLanguage[]>([]);
  const [loading, setLoading] = useState(true);
  const [languagesLoading, setLanguagesLoading] = useState(true);
  const navigate = useNavigate();

  useEffect(() => {
    const loadHistory = async () => {
      try {
        const data = await quizAPI.getQuizHistory();
        setHistory(data);
      } catch (error) {
        console.error('Failed to load quiz history:', error);
      } finally {
        setLoading(false);
      }
    };

    const loadUserLanguages = async () => {
      try {
        const data = await userLanguageAPI.getUserLanguages();
        setUserLanguages(data);
      } catch (error) {
        console.error('Failed to load user languages:', error);
      } finally {
        setLanguagesLoading(false);
      }
    };

    loadHistory();
    loadUserLanguages();
  }, []);

  const handleLogout = () => {
    logout();
    navigate('/login');
  };

  const [isAddingLanguage, setIsAddingLanguage] = useState(false);

  const handleAddLanguage = async (language: string) => {
    setIsAddingLanguage(true);
    try {
      const newLanguage = await userLanguageAPI.addLanguage({ language });
      setUserLanguages([...userLanguages, newLanguage]);
    } catch (error) {
      console.error('Failed to add language:', error);
      alert('Failed to add language. Please try again.');
    } finally {
      setIsAddingLanguage(false);
    }
  };

  const handleRemoveLanguage = async (languageId: number) => {
    try {
      await userLanguageAPI.removeLanguage(languageId);
      setUserLanguages(userLanguages.filter(lang => lang.id !== languageId));
    } catch (error) {
      console.error('Failed to remove language:', error);
      alert('Failed to remove language. Please try again.');
    }
  };

  const handleTakeQuiz = (language: string) => {
    navigate(`/quiz/${language}`);
  };

  const getLevelBadgeColor = (level: string) => {
    const colors: Record<string, string> = {
      A1: 'bg-gray-100 text-gray-800',
      A2: 'bg-blue-100 text-blue-800',
      B1: 'bg-green-100 text-green-800',
      B2: 'bg-yellow-100 text-yellow-800',
      C1: 'bg-purple-100 text-purple-800',
    };
    return colors[level] || 'bg-gray-100 text-gray-800';
  };

  return (
    <div className="min-h-screen bg-gray-50">
      <header className="bg-white shadow">
        <div className="max-w-7xl mx-auto px-4 sm:px-6 lg:px-8 py-4 flex justify-between items-center">
          <h1 className="text-2xl font-bold text-gray-900">Language Quiz Dashboard</h1>
          <Button variant="outline" onClick={handleLogout}>
            Logout
          </Button>
        </div>
      </header>

      <main className="max-w-7xl mx-auto px-4 sm:px-6 lg:px-8 py-8">
        <div className="mb-8">
          <Card>
            <CardHeader>
              <CardTitle>Welcome, {user?.username}!</CardTitle>
              <CardDescription>Your learning profile</CardDescription>
            </CardHeader>
            <CardContent>
              <div className="flex items-center justify-between">
                <div className="space-y-2">
                  <div>
                    <span className="text-sm text-muted-foreground">Email:</span>
                    <p className="font-medium">{user?.email}</p>
                  </div>
                  <div>
                    <span className="text-sm text-muted-foreground">Total Tests Completed:</span>
                    <p className="font-medium">{history.length}</p>
                  </div>
                </div>
              </div>
            </CardContent>
          </Card>
        </div>

        <div className="mb-8">
          <h2 className="text-xl font-bold mb-4">Your Languages</h2>
          {languagesLoading ? (
            <p className="text-center text-muted-foreground">Loading languages...</p>
          ) : (
            <div className="grid gap-4 md:grid-cols-2 lg:grid-cols-3">
              {userLanguages.map((language) => (
                <LanguageCard
                  key={language.id}
                  language={language}
                  onTakeQuiz={handleTakeQuiz}
                  onRemove={handleRemoveLanguage}
                />
              ))}
              <AddLanguageForm 
                onAdd={handleAddLanguage} 
                isAdding={isAddingLanguage}
                existingLanguages={userLanguages.map(lang => lang.language)}
              />
            </div>
          )}
        </div>

        <Card>
          <CardHeader>
            <CardTitle>Quiz History</CardTitle>
            <CardDescription>Your recent test results</CardDescription>
          </CardHeader>
          <CardContent>
            {loading ? (
              <p className="text-center text-muted-foreground">Loading...</p>
            ) : history.length === 0 ? (
              <p className="text-center text-muted-foreground">No quiz history yet. Take your first quiz!</p>
            ) : (
              <div className="space-y-4">
                {history.map((result) => (
                  <div
                    key={result.attemptId}
                    className="flex items-center justify-between p-4 border rounded-lg"
                  >
                    <div>
                      <h4 className="font-medium">{result.quizTitle}</h4>
                      <p className="text-sm text-muted-foreground">
                        {new Date(result.completedAt).toLocaleDateString()}
                      </p>
                    </div>
                    <div className="text-right">
                      <div className="flex items-center space-x-2">
                        <span className={`px-2 py-1 rounded-md text-sm font-medium ${getLevelBadgeColor(result.achievedLevel)}`}>
                          {result.achievedLevel}
                        </span>
                        <span className="font-medium">{result.percentage.toFixed(1)}%</span>
                      </div>
                      <p className="text-sm text-muted-foreground">
                        {result.correctAnswers}/{result.totalQuestions} correct
                      </p>
                    </div>
                  </div>
                ))}
              </div>
            )}
          </CardContent>
        </Card>
      </main>
    </div>
  );
}
