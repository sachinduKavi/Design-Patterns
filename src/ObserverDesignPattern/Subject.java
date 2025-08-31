package ObserverDesignPattern;

public interface Subject {
    public void subscribe(Observer observer);
    public void unsubscribe(Observer observer);
    public void notifyAllObservers();
    public void setNews(String paper);
    public String getNews();
}
