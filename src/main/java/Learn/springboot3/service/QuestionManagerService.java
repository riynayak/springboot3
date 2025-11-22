package Learn.springboot3.service;

import Learn.springboot3.pojo.Question;

import java.util.List;
import java.util.Optional;

public interface QuestionManagerService {

    public Optional<List<Question>> getQuestions();

    public Question getQuestionById(String id);

    public void createQuestion(Question question);
}
