package Adapter.question1;

public class DysonFan {
    public void startFan() {
        System.out.println("DysonFan startFan");
    }

    public void stopFan() {
        System.out.println("DysonFan stopFan");
    }

    public void setSpeed(int rpm) {
        System.out.println("DysonFan setSpeed " + rpm);
    }
}
