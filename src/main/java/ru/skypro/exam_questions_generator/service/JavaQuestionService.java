package ru.skypro.exam_questions_generator.service;

import model.Question;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;
import ru.skypro.exam_questions_generator.repository.QuestionRepository;

import java.util.*;


@Service
public class JavaQuestionService implements QuestionService {
    private final QuestionRepository repository;
    private final Random random = new Random();

    public JavaQuestionService(@Qualifier("javaQuestionRepository") QuestionRepository repository) {
        this.repository = repository;
    }

    @Override
    public Question add(String question, String answer) {
        Question newQuestion = new Question(question, answer);
        repository.add(newQuestion);
        return newQuestion;
    }

    @Override
    public Question add(Question question) {
        repository.add(question);
        return question;
    }

    @Override
    public Question remove(Question question) {
        repository.remove(question);
        return question;
    }

    @Override
    public Collection<Question> getAll() {
        return Collections.unmodifiableCollection(repository.getAll());
    }

    @Override
    public Question getRandomeQuestion() {
        if (repository.getAll().isEmpty()) {
            throw new RuntimeException("Список вопросов пуст");
        }
        List<Question> questionList = new ArrayList<>(repository.getAll());
        int index = random.nextInt(questionList.size());
        return questionList.get(index);
    }
}
