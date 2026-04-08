package ru.skypro.exam_questions_generator.service;


import java.util.Collection;

public interface QuestionService<Question> {
    model.Question add(String question, String answer);

    model.Question add(model.Question question);

    model.Question remove(model.Question question);

    Collection<Question> getAll();

    Question getRandomeQuestion();

}
