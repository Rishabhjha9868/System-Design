public class SmartBulb implements PowerControl, BrightnessControl {


    @Override
    public void turnOn() {
        System.out.println("Smart Bulb is turned ON.");
    }

    @Override
    public void turnOff() {
        System.out.println("Smart Bulb is turned OFF.");
    }

    public void setBrightness() {
        System.out.println("Smart Bulb brightness is set.");
    }
}
