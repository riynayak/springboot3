package Learn.springboot3.dao;

import Learn.springboot3.pojo.Question;

import java.util.List;
import java.util.Optional;

public interface QuestionDao {

    public Optional<Question> findById(String id);

    public List<Question> findAllSortedByTime();
    public void save(Question question);
}
