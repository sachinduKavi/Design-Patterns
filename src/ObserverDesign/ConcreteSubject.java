package ObserverDesign;

import java.util.ArrayList;

public class ConcreteSubject implements Subject{
    private ArrayList<Observer> observerList;
    private String state;

    ConcreteSubject(){
        observerList = new ArrayList<>();
    }

    @Override
    public void attach(Observer observer) {
        observerList.add(observer);
    }

    @Override
    public void detach(Observer observer) {
        observerList.remove(observer);
    }

    @Override
    public void notifyAllObservers() {
        for(Observer observer: observerList) {
            observer.update(state);
        }
    }

    @Override
    public String getState() {
        return this.state;
    }

    @Override
    public void setState(String state) {
        this.state = state;
        this.notifyAllObservers();
    }
}
