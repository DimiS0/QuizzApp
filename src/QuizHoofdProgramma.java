import java.util.Random;
import java.util.ArrayList;

public class QuizHoofdProgramma implements Observable {
    private ArrayList<Observer> observers = new ArrayList<>();
    private QuizScore quizScore;
    private String naam;
    private QuizFrame quizFrame;
    private QuizTimer quizTimer;

    private ArrayList<MultipleChoiceVraag> vragen = new ArrayList<>();
    private MultipleChoiceVraag huidigeVraag;
    private int vraagNummer = 0;
    private Random random = new Random();

    public QuizHoofdProgramma() {
        this.quizFrame = new QuizFrame(this);
        addObserver(quizFrame);
        this.quizTimer = new QuizTimer();
        quizTimer.addObserver(quizFrame);

    }

    public void QuizHoofdProgrammaStart(String naam1) {
        this.naam = naam1;
        this.quizScore = new QuizScore(naam);
        quizScore.QuizScoresInzetten(naam);

        vragen.add(new MultipleChoiceVraag("Wat is 2+2?", "4", new String[]{"2", "3", "4", "5"}));
        vragen.add(new MultipleChoiceVraag("Wat is de hoofdstad van Nederland?", "Amsterdam", new String[]{"Amsterdam", "Den Haag", "Eindhoven", "Rotterdam"}));
        vragen.add(new MultipleChoiceVraag("Wat is 10x10?", "100", new String[]{"50", "80", "99", "100"}));
        vragen.add(new MultipleChoiceVraag("Wat is de beste game?", "Destiny 2", new String[]{"Fortnite", "Destiny 2", "Call Of duty 7", "Gta 3"}));
        vragen.add(new MultipleChoiceVraag("Wat is de hoofdstad van Bulgarije?", "Sofia", new String[]{"Sofia", "Varna", "Dobrich", "Shumen"}));
        vragen.add(new MultipleChoiceVraag("Wat is 10x5?", "50", new String[]{"5", "10", "50", "500"}));
        vragen.add(new MultipleChoiceVraag("Welke dag is het vandaag?", "Vrijdag", new String[]{"Vrijdag", "Maandag", "Donderdag", "Woensdag"}));
        vragen.add(new MultipleChoiceVraag("Wat is de lekerste fastfood?", "KFC", new String[]{"MAC", "KFC", "BK", "Sub"}));
        vragen.add(new MultipleChoiceVraag("Wat is de slechtste fastfood?", "MAC", new String[]{"MAC", "KFC", "BK", "Sub"}));
        vragen.add(new MultipleChoiceVraag("Wat is 2-1?", "1", new String[]{"2", "3", "4", "1"}));

        quizFrame.QuizFrameSpelen();
        quizTimer.startTimer();
        volgendeVraag();
    }

    public void volgendeVraag() {
        if (vraagNummer >= 10) {
            quizTimer.stopTimer();
            notifyObservers(naam+" je hebt " + quizScore.getScore()+"/10");
            return;
        }
        int index = random.nextInt(vragen.size());
        huidigeVraag = vragen.get(index);
        vragen.remove(index);
        vraagNummer++;
        quizFrame.toonVraag(huidigeVraag, vraagNummer);
    }

    public boolean checkAntwoord(String antwoord) {
        if (huidigeVraag.checkAntwoord(antwoord)) {
            quizScore.QuizScoresVerhogen();
            return true;
        }
        return false;
    }

    @Override
    public void addObserver(Observer observer) {
        observers.add(observer);
    }

    @Override
    public void removeObserver(Observer observer) {
        observers.remove(observer);

    }

    @Override
    public void notifyObservers(Object args) {
        for (Observer observer : observers) {
            observer.update(this, args);
        }

    }
}