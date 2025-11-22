package Learn.springboot3.pojo;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.concurrent.atomic.AtomicLong;


public class Question {

    public static final AtomicLong counter = new AtomicLong(0);
    private String id;
    private  String title;
    private  String description;
    private  LocalDateTime createdAt;
    private  String createdBy;
    private LocalDateTime updatedAt;
    private Long score=0L;
    HashMap<String, VOTE_TYPE> voteMap;

    public Question(String title, String description, String createdBy){
        this.createdAt = LocalDateTime.now();
        this.description = description;
        this.title = title;
        this.createdBy = createdBy;
        this.score=0L;
        this.updatedAt = this.createdAt;
        this.id = String.format("Q-%2d", counter.incrementAndGet());


    }

    public String getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public String getDescription() {
        return description;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public String getCreatedBy() {
        return createdBy;
    }

    public LocalDateTime getUpdatedAt() {
        return updatedAt;
    }

    public Long getScore() {
        return score;
    }

    public void setUpdatedAt(LocalDateTime updatedAt) {
        this.updatedAt = updatedAt;
    }

    public void upVote() {
        this.score++;
    }

    public void downVote() {
        this.score--;
    }

    public Question() {
    }
}
