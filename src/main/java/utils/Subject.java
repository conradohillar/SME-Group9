package utils;

import java.util.ArrayList;
import java.util.List;

public abstract class Subject {
    private final List<Observer> observers = new ArrayList<>();

    public void addObserver(Observer subscriber) {
        observers.add(subscriber);
    }

    public void removeObserver(Observer subscriber) {
        observers.remove(subscriber);
    }

    protected void notifyObservers() {
        for (Observer subscriber : observers) {
            subscriber.update();
        }
    }
}
