package ObserverDesign;

public interface Subject {
    public void attach(Observer observer);
    public void detach(Observer observer);
    public void notifyAllObservers();
    public String getState();
    void setState(String state);
}
