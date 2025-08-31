package ObserverDesignPattern;

public class ConcreteObserver implements Observer{
    private String name;

    ConcreteObserver(String name) {
        this.name = name;
    }

    @Override
    public void update(String news) {
        System.out.println(name + " updated about the " + news);
    }
}
