-- Sample Quiz Data Initialization Script

-- English Placement Quiz
INSERT INTO quizzes (title, description, language, quiz_type, total_questions, passing_score)
VALUES ('English Placement Test', 'Determine your English proficiency level', 'English', 'PLACEMENT', 20, 12);

-- Get the quiz ID (assuming it's 1 for this example)
-- In practice, you would use a sequence or get the ID after insertion

-- Grammar Questions (Easy - A1/A2)
INSERT INTO questions (quiz_id, question_text, difficulty, category, points)
VALUES 
(1, 'I ___ a student.', 'EASY', 'Grammar', 1),
(1, 'She ___ to school every day.', 'EASY', 'Grammar', 1),
(1, 'What ___ your name?', 'EASY', 'Grammar', 1);

-- Choices for question 1
INSERT INTO choices (question_id, choice_text, is_correct, choice_order)
VALUES 
(1, 'am', true, 1),
(1, 'is', false, 2),
(1, 'are', false, 3),
(1, 'be', false, 4);

-- Choices for question 2
INSERT INTO choices (question_id, choice_text, is_correct, choice_order)
VALUES 
(2, 'go', false, 1),
(2, 'goes', true, 2),
(2, 'going', false, 3),
(2, 'went', false, 4);

-- Choices for question 3
INSERT INTO choices (question_id, choice_text, is_correct, choice_order)
VALUES 
(3, 'am', false, 1),
(3, 'is', true, 2),
(3, 'are', false, 3),
(3, 'be', false, 4);

-- Grammar Questions (Medium - B1/B2)
INSERT INTO questions (quiz_id, question_text, difficulty, category, points)
VALUES 
(1, 'If I ___ you, I would accept the offer.', 'MEDIUM', 'Grammar', 1),
(1, 'The report ___ by tomorrow.', 'MEDIUM', 'Grammar', 1),
(1, 'I wish I ___ more time to study.', 'MEDIUM', 'Grammar', 1);

-- Choices for question 4
INSERT INTO choices (question_id, choice_text, is_correct, choice_order)
VALUES 
(4, 'am', false, 1),
(4, 'was', false, 2),
(4, 'were', true, 3),
(4, 'be', false, 4);

-- Choices for question 5
INSERT INTO choices (question_id, choice_text, is_correct, choice_order)
VALUES 
(5, 'must complete', false, 1),
(5, 'must be completed', true, 2),
(5, 'must completing', false, 3),
(5, 'must to complete', false, 4);

-- Choices for question 6
INSERT INTO choices (question_id, choice_text, is_correct, choice_order)
VALUES 
(6, 'have', false, 1),
(6, 'has', false, 2),
(6, 'had', true, 3),
(6, 'having', false, 4);

-- Vocabulary Questions (Easy)
INSERT INTO questions (quiz_id, question_text, difficulty, category, points)
VALUES 
(1, 'The opposite of "hot" is ___.', 'EASY', 'Vocabulary', 1),
(1, 'A place where you can buy books is called a ___.', 'EASY', 'Vocabulary', 1);

-- Choices for question 7
INSERT INTO choices (question_id, choice_text, is_correct, choice_order)
VALUES 
(7, 'warm', false, 1),
(7, 'cold', true, 2),
(7, 'cool', false, 3),
(7, 'freezing', false, 4);

-- Choices for question 8
INSERT INTO choices (question_id, choice_text, is_correct, choice_order)
VALUES 
(8, 'library', false, 1),
(8, 'bookstore', true, 2),
(8, 'museum', false, 3),
(8, 'cinema', false, 4);

-- Vocabulary Questions (Medium)
INSERT INTO questions (quiz_id, question_text, difficulty, category, points)
VALUES 
(1, 'The company''s profits have ___ significantly this year.', 'MEDIUM', 'Vocabulary', 1),
(1, 'She has a very ___ personality; everyone likes her.', 'MEDIUM', 'Vocabulary', 1);

-- Choices for question 9
INSERT INTO choices (question_id, choice_text, is_correct, choice_order)
VALUES 
(9, 'increased', true, 1),
(9, 'decreased', false, 2),
(9, 'remained', false, 3),
(9, 'vanished', false, 4);

-- Choices for question 10
INSERT INTO choices (question_id, choice_text, is_correct, choice_order)
VALUES 
(10, 'arrogant', false, 1),
(10, 'pleasant', true, 2),
(10, 'boring', false, 3),
(10, 'difficult', false, 4);

-- Vocabulary Questions (Hard - C1)
INSERT INTO questions (quiz_id, question_text, difficulty, category, points)
VALUES 
(1, 'The politician''s speech was full of ___ rhetoric.', 'HARD', 'Vocabulary', 1),
(1, 'The scientist''s research has ___ implications for medicine.', 'HARD', 'Vocabulary', 1);

-- Choices for question 11
INSERT INTO choices (question_id, choice_text, is_correct, choice_order)
VALUES 
(11, 'inflammatory', true, 1),
(11, 'peaceful', false, 2),
(11, 'boring', false, 3),
(11, 'simple', false, 4);

-- Choices for question 12
INSERT INTO choices (question_id, choice_text, is_correct, choice_order)
VALUES 
(12, 'minor', false, 1),
(12, 'profound', true, 2),
(12, 'simple', false, 3),
(12, 'unclear', false, 4);

-- Reading Comprehension (Medium)
INSERT INTO questions (quiz_id, question_text, difficulty, category, points)
VALUES 
(1, 'Read: "Despite the challenges, the team completed the project on time." What does "despite" mean?', 'MEDIUM', 'Reading Comprehension', 1),
(1, 'Read: "The conference will commence at 9 AM sharp." What does "commence" mean?', 'MEDIUM', 'Reading Comprehension', 1);

-- Choices for question 13
INSERT INTO choices (question_id, choice_text, is_correct, choice_order)
VALUES 
(13, 'because of', false, 1),
(13, 'in spite of', true, 2),
(13, 'due to', false, 3),
(13, 'thanks to', false, 4);

-- Choices for question 14
INSERT INTO choices (question_id, choice_text, is_correct, choice_order)
VALUES 
(14, 'end', false, 1),
(14, 'begin', true, 2),
(14, 'postpone', false, 3),
(14, 'cancel', false, 4);

-- Reading Comprehension (Hard)
INSERT INTO questions (quiz_id, question_text, difficulty, category, points)
VALUES 
(1, 'The article''s tone can best be described as ___.', 'HARD', 'Reading Comprehension', 1),
(1, 'What is the main argument presented in the passage?', 'HARD', 'Reading Comprehension', 1);

-- Choices for question 15
INSERT INTO choices (question_id, choice_text, is_correct, choice_order)
VALUES 
(15, 'objective and analytical', true, 1),
(15, 'emotional and biased', false, 2),
(15, 'humorous and light', false, 3),
(15, 'aggressive and hostile', false, 4);

-- Choices for question 16
INSERT INTO choices (question_id, choice_text, is_correct, choice_order)
VALUES 
(16, 'Technology is harmful', false, 1),
(16, 'Balanced approach is necessary', true, 2),
(16, 'Change is impossible', false, 3),
(16, 'Tradition is best', false, 4);

-- Grammar (Hard - C1)
INSERT INTO questions (quiz_id, question_text, difficulty, category, points)
VALUES 
(1, 'Rarely ___ such dedication in young professionals.', 'HARD', 'Grammar', 1),
(1, '___ the circumstances, we decided to proceed.', 'HARD', 'Grammar', 1);

-- Choices for question 17
INSERT INTO choices (question_id, choice_text, is_correct, choice_order)
VALUES 
(17, 'we see', false, 1),
(17, 'do we see', true, 2),
(17, 'we have seen', false, 3),
(17, 'have we seen', false, 4);

-- Choices for question 18
INSERT INTO choices (question_id, choice_text, is_correct, choice_order)
VALUES 
(18, 'Despite', false, 1),
(18, 'Given', true, 2),
(18, 'Although', false, 3),
(18, 'However', false, 4);

-- Additional Questions to reach 20
INSERT INTO questions (quiz_id, question_text, difficulty, category, points)
VALUES 
(1, 'Choose the correct form: "Neither John nor his friends ___ coming."', 'MEDIUM', 'Grammar', 1),
(1, 'Identify the error: "She don''t like coffee."', 'EASY', 'Grammar', 1);

-- Choices for question 19
INSERT INTO choices (question_id, choice_text, is_correct, choice_order)
VALUES 
(19, 'is', false, 1),
(19, 'are', true, 2),
(19, 'was', false, 3),
(19, 'were', false, 4);

-- Choices for question 20
INSERT INTO choices (question_id, choice_text, is_correct, choice_order)
VALUES 
(20, 'No error', false, 1),
(20, 'don''t should be doesn''t', true, 2),
(20, 'like should be likes', false, 3),
(20, 'coffee should be coffees', false, 4);
