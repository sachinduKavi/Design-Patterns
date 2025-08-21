public class Singleton {

    static Singleton singleton = null;
    private Singleton() {
        System.out.println("Newly object created");
    }

    int value;
    public void setValue(int value) {
        this.value = value;
    }

    public static Singleton getInstance() {
        if(singleton == null) {
            singleton = new Singleton();
        }

        return singleton;
    }

}
