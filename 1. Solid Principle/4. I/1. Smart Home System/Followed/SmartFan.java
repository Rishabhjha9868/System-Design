public class SmartFan implements PowerControl, SpeedControl {

    @Override
    public void turnOn() {
        System.out.println("Smart Fan is turned ON.");
    }

    @Override
    public void turnOff() {
        System.out.println("Smart Fan is turned OFF.");
    }

    @Override
    public void changeSpeed(int speed) {
        System.out.println("Smart Fan speed is set to " + speed + ".");
    }

}
