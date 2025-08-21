package Adapter.question1;

public class NestThermostat {
    public void enable() {
        System.out.println("Nest Thermostat enabled");
    }

    public void disable() {
        System.out.println("Nest Thermostat disabled");
    }

    public void changeTemperature(double temperature) {
        System.out.println("Nest Thermostat changed temperature: " + temperature);
    }
}
