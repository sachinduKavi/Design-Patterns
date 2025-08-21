package Adapter.question1;

public class PhilipsHueLightAdapter implements SmartDevice{
    private PhilipsHueLight philipsHueLight;

    PhilipsHueLightAdapter(){
        philipsHueLight = new PhilipsHueLight();
    }

    @Override
    public void turnOn() {
        philipsHueLight.powerUp();
    }

    @Override
    public void turnOff() {
        philipsHueLight.powerDown();
    }

    @Override
    public void setLevel(int level) {
        philipsHueLight.adjustBrightness(level);
    }
}
