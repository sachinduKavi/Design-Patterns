package Adapter.question1;

public class NestThermostatAdapter implements SmartDevice{
    NestThermostat nestThermostat;

    NestThermostatAdapter(NestThermostat nestThermostat) {
        this.nestThermostat = nestThermostat;
    }

    @Override
    public void turnOn() {
        nestThermostat.enable();
    }

    @Override
    public void turnOff() {
        nestThermostat.disable();
    }

    @Override
    public void setLevel(int level) {
        nestThermostat.changeTemperature(level);
    }
}
