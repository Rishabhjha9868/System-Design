public class Main {
    public static void main(String[] args) {
        SmartFan smartFan = new SmartFan();
        smartFan.turnOn();
        smartFan.changeSpeed(3);
        smartFan.turnOff();

        System.out.println();

        SmartBulb smartBulb = new SmartBulb();
        smartBulb.turnOn();
        smartBulb.setBrightness();
        smartBulb.turnOff();
    }
    
}
