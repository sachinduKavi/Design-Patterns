package ObserverDesign;

public class Running {
    public static void main(String[] args) {
        ConcreteSubject concreteSubject = new ConcreteSubject();
        concreteSubject.attach(new ConcreteObserver("Rashi"));
        concreteSubject.attach(new ConcreteObserver("Laya"));
        concreteSubject.attach(new ConcreteObserver("Sachindu"));


        concreteSubject.setState("No Book Deposit 7500");
    }
}
