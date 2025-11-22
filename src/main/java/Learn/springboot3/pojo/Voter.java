package Learn.springboot3.pojo;

public class Voter extends User{
    String questionId;
    VOTE_TYPE voteType;

    public Voter(String id, String questionId, VOTE_TYPE voteType) {
        super(id);
        this.questionId = questionId;
        this.voteType = voteType;
    }

    public String getQuestionId() {
        return questionId;
    }

    public void setQuestionId(String questionId) {
        this.questionId = questionId;
    }

    public VOTE_TYPE getVoteType() {
        return voteType;
    }

    public void setVoteType(VOTE_TYPE voteType) {
        this.voteType = voteType;
    }
}
