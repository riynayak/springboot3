package Learn.springboot3.dao;

import Learn.springboot3.pojo.Question;
import org.springframework.stereotype.Repository;

import java.util.*;

@Repository
public class QuestionDaoImpl implements QuestionDao{

    Map<String, Question> questionMap = new HashMap<>();
    @Override
    public Optional<Question> findById(String id) {
        return Optional.ofNullable(questionMap.get(id));
    }

    @Override
    public List<Question> findAllSortedByTime() {

        return questionMap.values().stream()
                .sorted(Comparator.comparing(Question:: getCreatedAt).reversed())
                .toList();
    }

    @Override
    public void save(Question question) {
        questionMap.put(question.getId(), question);
    }
}
