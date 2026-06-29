public class BillService {

    public void generateBill(String customerName,double amount,String discountType) {
         double discount = 0;
        if (discountType.equals("Festival")) {
            discount = amount * 0.20;
        } else if (discountType.equals("Student")) {
            discount = amount * 0.10;
        } else if (discountType.equals("Premium")) {
            discount = amount * 0.15;
        } else {
            discount = 0;
        }
        double finalAmount = amount - discount;
        System.out.println("-------- BILL --------");
        System.out.println("Customer : " + customerName);
        System.out.println("Original Amount : " + amount);
        System.out.println("Discount Type : " + discountType);
        System.out.println("Discount : " + discount);
        System.out.println("Final Amount : " + finalAmount);

    }

}