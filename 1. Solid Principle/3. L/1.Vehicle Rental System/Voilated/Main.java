public class Main {
    public static void main(String[] args) {
        Vehicle v1 = new Car();
        v1.StartEngine();
        v1.StopEngine();
        Vehicle v2 = new Bike();
        v2.StartEngine();
        v2.StopEngine();
        Vehicle v3 = new Cycle();
        v3.StartEngine();
        v3.StopEngine();
    }
}
