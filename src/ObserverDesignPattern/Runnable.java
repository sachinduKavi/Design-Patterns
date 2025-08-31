package ObserverDesignPattern;

public class Runnable {
    public static void main(String[] args) {
        Observer layaObserver = new ConcreteObserver("Laya");
        Observer sachinduObserver = new ConcreteObserver("Sachindu");

        Subject subject = new ConcreteSubject();

        subject.subscribe(layaObserver);
        subject.subscribe(sachinduObserver);


        subject.setNews("Nimal lansa hire geya");
        subject.setNews("Apa matha muda hariya");
    }
}
