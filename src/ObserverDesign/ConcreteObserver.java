package ObserverDesign;

public class ConcreteObserver implements Observer{
    private String name;
    public ConcreteObserver(String name) {
        this.name = name;
    }

    @Override
    public void update(String message) {
        System.out.println(this.name + " received " + message);
    }
}
