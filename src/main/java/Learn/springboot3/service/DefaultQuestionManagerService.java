package Learn.springboot3.service;

import Learn.springboot3.dao.QuestionDao;
import Learn.springboot3.exception.ResourceNotFoundException;
import Learn.springboot3.pojo.Question;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class DefaultQuestionManagerService implements QuestionManagerService{



    @Autowired
    QuestionDao questionDao;


    @Override
    public Optional<List<Question>> getQuestions() {
        List<Question> questionList = questionDao.findAllSortedByTime();
        if (questionList == null || questionList.size() == 0){
            return Optional.empty();
        }
        return Optional.of(questionList);
    }

    @Override
    public Question getQuestionById(String id) {
        Optional<Question> question = questionDao.findById(id);
        if (question.isEmpty()){
            throw new ResourceNotFoundException("question for questionId "+id+" not found ");
        }
        return question.get();

    }

    @Override
    public void createQuestion(Question question) {
        questionDao.save(question);
    }
}
