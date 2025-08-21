package Adapter.question1;

public class DysonFanAdapter implements SmartDevice{
    DysonFan dysonFan;

    DysonFanAdapter() {
        dysonFan = new DysonFan();
    }

    @Override
    public void turnOn() {
        dysonFan.startFan();
    }

    @Override
    public void turnOff() {
        dysonFan.stopFan();
    }

    @Override
    public void setLevel(int level) {
        dysonFan.setSpeed(level);
    }
}
