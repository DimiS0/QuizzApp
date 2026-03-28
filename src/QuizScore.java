import java.util.HashMap;

public class QuizScore {
    String naam;
    private int score  = 0;
    HashMap<String, Integer> quizScores = new HashMap<String, Integer>();

    public QuizScore(String naam) {
        this.naam = naam;
        quizScores = new HashMap<>();

    }
    public void QuizScoresInzetten(String naam){
        quizScores.put(naam, score);
        System.out.println(quizScores);
    }
    public void QuizScoresVerhogen(){
        score++;
        quizScores.put(naam, score);
        System.out.println(quizScores);
    }
    public int getScore() {
        return score;
    }
}
