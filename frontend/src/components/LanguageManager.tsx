import { useState } from 'react';
import { Plus, X, BookOpen, Trophy } from 'lucide-react';
import { Button } from '../components/ui/button';
import { Card, CardContent, CardHeader, CardTitle } from '../components/ui/card';
import { Select } from '../components/ui/select';
import type { UserLanguage } from '../types';

const AVAILABLE_LANGUAGES = [
  'English',
  'Spanish',
  'French',
  'German',
  'Italian',
  'Portuguese',
  'Chinese',
  'Japanese',
  'Korean',
  'Arabic',
  'Russian',
  'Dutch',
];

interface LanguageCardProps {
  language: UserLanguage;
  onRemove: (id: number) => void;
  onTakeQuiz: (language: string) => void;
}

function LanguageCard({ language, onRemove, onTakeQuiz }: LanguageCardProps) {
  return (
    <Card className="relative">
      <button
        onClick={() => onRemove(language.id)}
        className="absolute top-2 right-2 text-gray-400 hover:text-red-500 transition-colors"
        title="Remove language"
      >
        <X className="h-4 w-4" />
      </button>
      
      <CardHeader>
        <CardTitle className="flex items-center gap-2">
          <BookOpen className="h-5 w-5" />
          {language.language}
        </CardTitle>
      </CardHeader>
      
      <CardContent>
        <div className="space-y-3">
          {language.currentLevel && (
            <div className="flex items-center gap-2 text-sm">
              <Trophy className="h-4 w-4 text-yellow-500" />
              <span>Level: <strong>{language.currentLevel}</strong></span>
            </div>
          )}
          
          <div className="text-sm text-gray-600">
            {language.hasTakenPlacement ? (
              <span>Placement test completed</span>
            ) : (
              <span>No placement test taken yet</span>
            )}
          </div>
          
          {language.lastQuizAt && (
            <div className="text-xs text-gray-500">
              Last quiz: {new Date(language.lastQuizAt).toLocaleDateString()}
            </div>
          )}
          
          <Button
            onClick={() => onTakeQuiz(language.language)}
            className="w-full mt-2"
            variant={language.hasTakenPlacement ? "outline" : "default"}
          >
            {language.hasTakenPlacement ? 'Take Another Quiz' : 'Take Placement Test'}
          </Button>
        </div>
      </CardContent>
    </Card>
  );
}

interface AddLanguageFormProps {
  onAdd: (language: string) => Promise<void>;
  isAdding: boolean;
  existingLanguages: string[];
}

function AddLanguageForm({ onAdd, isAdding, existingLanguages }: AddLanguageFormProps) {
  const [newLanguage, setNewLanguage] = useState('');
  const [isFormVisible, setIsFormVisible] = useState(false);

  // Filter out languages that user already has
  const availableLanguages = AVAILABLE_LANGUAGES.filter(
    lang => !existingLanguages.includes(lang)
  );

  const handleSubmit = async (e: React.FormEvent) => {
    e.preventDefault();
    if (!newLanguage) return;
    
    await onAdd(newLanguage);
    setNewLanguage('');
    setIsFormVisible(false);
  };

  if (!isFormVisible) {
    return (
      <Card className="border-dashed border-2 hover:border-primary transition-colors cursor-pointer">
        <CardContent 
          className="flex items-center justify-center h-48"
          onClick={() => setIsFormVisible(true)}
        >
          <div className="text-center">
            <Plus className="h-12 w-12 mx-auto text-gray-400 mb-2" />
            <p className="text-gray-600">Add a new language</p>
          </div>
        </CardContent>
      </Card>
    );
  }

  return (
    <Card className="border-2 border-primary">
      <CardHeader>
        <CardTitle>Add New Language</CardTitle>
      </CardHeader>
      <CardContent>
        <form onSubmit={handleSubmit} className="space-y-4">
          <Select
            value={newLanguage}
            onChange={(e) => setNewLanguage(e.target.value)}
            disabled={isAdding || availableLanguages.length === 0}
          >
            <option value="">
              {availableLanguages.length === 0 
                ? 'All languages added' 
                : 'Select a language...'}
            </option>
            {availableLanguages.map((lang) => (
              <option key={lang} value={lang}>
                {lang}
              </option>
            ))}
          </Select>
          <div className="flex gap-2">
            <Button type="submit" disabled={isAdding || !newLanguage}>
              {isAdding ? 'Adding...' : 'Add Language'}
            </Button>
            <Button
              type="button"
              variant="outline"
              onClick={() => {
                setIsFormVisible(false);
                setNewLanguage('');
              }}
              disabled={isAdding}
            >
              Cancel
            </Button>
          </div>
        </form>
      </CardContent>
    </Card>
  );
}

export { LanguageCard, AddLanguageForm };
