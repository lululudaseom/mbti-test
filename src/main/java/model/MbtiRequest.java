package model;

public class MbtiRequest {
    private int[] answers;   // 12개 답 (1~5)

    public MbtiRequest() {
    }

    public int[] getAnswers() {
        return answers;
    }

    public void setAnswers(int[] answers) {
        this.answers = answers;
    }
}
