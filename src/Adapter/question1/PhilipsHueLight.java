package Adapter.question1;

public class PhilipsHueLight {
    public void powerUp() {
        System.out.println("Powered up Philips Hue Light");
    }

    public void powerDown() {
        System.out.println("Powered down Philips Hue Light");
    }

    public void adjustBrightness(double percentage) {
        System.out.println("Adjusting Philips Hue Light " + percentage);
    }
}
