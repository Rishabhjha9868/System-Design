public class Main {
    public static void main(String[] args) {
        SmartDevice smartDevice = new SmartFan();
        smartDevice.turnOn();
        smartDevice.changeSpeed();
        smartDevice.turnOff();

        smartDevice = new SmartBulb();
        smartDevice.turnOn();
        smartDevice.changeBrightness();
        smartDevice.turnOff();
    }
}
