package ObserverDesignPattern;

import java.util.ArrayList;
import java.util.List;

public class ConcreteSubject implements Subject{
    List<Observer> observerList = new ArrayList<Observer>();
    String news = "";

    @Override
    public void subscribe(Observer observer) {
        observerList.add(observer);
    }

    @Override
    public void unsubscribe(Observer observer) {
        observerList.remove(observer);
    }

    @Override
    public void notifyAllObservers() {
        for(Observer o: observerList) {
            o.update(news);
        }
    }

    @Override
    public void setNews(String paper) {
        this.news = paper;
        notifyAllObservers();
    }

    @Override
    public String getNews() {
        return this.news;
    }
}
