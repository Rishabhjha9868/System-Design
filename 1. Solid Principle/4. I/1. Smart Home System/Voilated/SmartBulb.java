class SmartBulb implements SmartDevice{
    public void turnOff(){
        System.out.println("Bulb must turn off while not in use ");
    }
    public void turnOn(){
        System.out.println("Bulb must turn on while in use ");
    }
    public void changeBrightness(){
        System.out.println("Bulb brightness can be changed ");
    }
    public void changeSpeed(){
        // Invalid operation for SmartBulb, so we can leave it empty or throw an exception
    }
}