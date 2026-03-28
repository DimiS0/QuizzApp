import javax.swing.Timer;
import java.util.ArrayList;

public class QuizTimer implements Observable {
    private ArrayList<Observer> observers = new ArrayList<>();
    private int minuten = 0;
    private int second= 0;
    private Timer timer;

    public QuizTimer(){
        timer = new Timer(1000, e -> {
        second++;
        if (second >= 60) {
            second = 0;
            minuten++;
        }
            notifyObservers(minuten + ":" + second);
        });
    }

    public void startTimer(){
        timer.start();
    }
    public void stopTimer(){
        timer.stop();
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
