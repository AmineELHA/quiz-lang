import React, { useEffect, useState } from 'react';
import { useNavigate, useParams } from 'react-router-dom';
import { useAuth } from '../contexts/AuthContext';
import { quizAPI } from '../services/api';
import { Button } from '../components/ui/button';
import { Card, CardContent, CardDescription, CardHeader, CardTitle } from '../components/ui/card';
import type { Quiz, Answer } from '../types';

export default function QuizPage() {
  const { user } = useAuth();
  const { language } = useParams<{ language: string }>();
  const [quiz, setQuiz] = useState<Quiz | null>(null);
  const [currentQuestion, setCurrentQuestion] = useState(0);
  const [answers, setAnswers] = useState<Answer[]>([]);
  const [selectedChoice, setSelectedChoice] = useState<number | null>(null);
  const [loading, setLoading] = useState(true);
  const [submitting, setSubmitting] = useState(false);
  const navigate = useNavigate();

  useEffect(() => {
    const loadQuiz = async () => {
      if (!user) return;
      
      // Use language from URL params, fallback to user's chosen language
      const quizLanguage = language || user.chosenLanguage;
      
      try {
        const data = await quizAPI.getPlacementQuiz(quizLanguage);
        setQuiz(data);
      } catch (error) {
        console.error('Failed to load quiz:', error);
      } finally {
        setLoading(false);
      }
    };

    loadQuiz();
  }, [user, language]);

  const handleNextQuestion = () => {
    if (selectedChoice === null || !quiz) return;

    const newAnswers = [
      ...answers,
      {
        questionId: quiz.questions[currentQuestion].id,
        selectedChoiceId: selectedChoice,
      },
    ];
    setAnswers(newAnswers);
    setSelectedChoice(null);

    if (currentQuestion < quiz.questions.length - 1) {
      setCurrentQuestion(currentQuestion + 1);
    } else {
      handleSubmitQuiz(newAnswers);
    }
  };

  const handleSubmitQuiz = async (finalAnswers: Answer[]) => {
    if (!quiz) return;

    setSubmitting(true);
    try {
      await quizAPI.submitQuiz({
        quizId: quiz.id,
        answers: finalAnswers,
      });
      navigate('/dashboard');
    } catch (error) {
      console.error('Failed to submit quiz:', error);
    } finally {
      setSubmitting(false);
    }
  };

  if (loading) {
    return (
      <div className="flex items-center justify-center min-h-screen">
        <p>Loading quiz...</p>
      </div>
    );
  }

  if (!quiz) {
    return (
      <div className="flex items-center justify-center min-h-screen">
        <Card className="w-full max-w-md">
          <CardHeader>
            <CardTitle>Quiz Not Found</CardTitle>
            <CardDescription>Unable to load the placement quiz.</CardDescription>
          </CardHeader>
          <CardContent>
            <Button onClick={() => navigate('/dashboard')}>Back to Dashboard</Button>
          </CardContent>
        </Card>
      </div>
    );
  }

  const question = quiz.questions[currentQuestion];
  const progress = ((currentQuestion + 1) / quiz.questions.length) * 100;

  return (
    <div className="min-h-screen bg-gray-50 py-8">
      <div className="max-w-3xl mx-auto px-4">
        <div className="mb-6">
          <div className="flex justify-between items-center mb-2">
            <h1 className="text-2xl font-bold">{quiz.title}</h1>
            <span className="text-sm text-muted-foreground">
              Question {currentQuestion + 1} of {quiz.questions.length}
            </span>
          </div>
          <div className="w-full bg-gray-200 rounded-full h-2">
            <div
              className="bg-primary h-2 rounded-full transition-all duration-300"
              style={{ width: `${progress}%` }}
            />
          </div>
        </div>

        <Card>
          <CardHeader>
            <div className="flex justify-between items-start">
              <div>
                <CardTitle className="text-lg">{question.questionText}</CardTitle>
                <CardDescription className="mt-2">
                  <span className="inline-block px-2 py-1 text-xs rounded-md bg-gray-100">
                    {question.category}
                  </span>
                  <span className="inline-block ml-2 px-2 py-1 text-xs rounded-md bg-gray-100">
                    {question.difficulty}
                  </span>
                </CardDescription>
              </div>
            </div>
          </CardHeader>
          <CardContent>
            <div className="space-y-3">
              {question.choices
                .sort((a, b) => a.choiceOrder - b.choiceOrder)
                .map((choice) => (
                  <button
                    key={choice.id}
                    onClick={() => setSelectedChoice(choice.id)}
                    className={`w-full text-left p-4 rounded-lg border-2 transition-colors ${
                      selectedChoice === choice.id
                        ? 'border-primary bg-primary/10'
                        : 'border-gray-200 hover:border-gray-300'
                    }`}
                  >
                    {choice.choiceText}
                  </button>
                ))}
            </div>

            <div className="mt-6 flex justify-between">
              <Button
                variant="outline"
                onClick={() => navigate('/dashboard')}
                disabled={submitting}
              >
                Cancel
              </Button>
              <Button
                onClick={handleNextQuestion}
                disabled={selectedChoice === null || submitting}
              >
                {currentQuestion < quiz.questions.length - 1
                  ? 'Next Question'
                  : submitting
                  ? 'Submitting...'
                  : 'Submit Quiz'}
              </Button>
            </div>
          </CardContent>
        </Card>
      </div>
    </div>
  );
}
