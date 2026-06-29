 class SmartFan implements SmartDevice {
        public void turnOff() {
            System.out.println("Fan must turn off while not in use ");
        }
    
        public void turnOn() {
            System.out.println("Fan must turn on while in use ");
        }
    
        public void changeBrightness() {
            // Invalid operation for SmartFan, so we can leave it empty or throw an exception
        }
    
        public void changeSpeed() {
            System.out.println("Fan speed can be changed ");
        }
    
}
