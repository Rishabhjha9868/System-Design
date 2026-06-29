public class Printer {
    
    private static Printer printer = new Printer();

    private Printer() {
    }

    public static Printer getPrinter() {
        return printer;
    }
}
