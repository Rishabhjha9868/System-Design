public class Main {
    public static void main(String[] args) {
        Discount discount1 = new Festival();
        discount1.discount();
        Discount discount2 = new Premium();
        discount2.discount();
        Discount discount3 = new Student();
        discount3.discount();

    }
}
