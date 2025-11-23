package obs;

import java.lang.reflect.Array;
import java.util.ArrayList;

public class ObservableImpl implements Observable {

    ArrayList<Observer> observers = new ArrayList<Observer>();
    private int state;
    @Override
    public void subscribe(Observer o) {
    observers.add(o);
    }

    @Override
    public void unsubscribe(Observer o) {
        observers.remove(o);
    }

    @Override
    public void notifyObservers() {
        observers.forEach(observer -> observer.update(this.state));
    }

    public void setState(int state) {
        this.state = state;
        this.notifyObservers();
    }

    public int getState() {
        return state;
    }
}
