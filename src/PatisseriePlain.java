import java.util.Scanner;

public class PatisseriePlain {

    public String cakeName;
    public double basePrice;
    public int stockQuantity;

    public static final double SERVICE_CHARGE = 0.05;

    public void processSale(int quantity) {
        if (quantity > stockQuantity) {
            System.err.println("Stock not enough! Available: " + stockQuantity);
            return;
        }

        double subtotal = basePrice * quantity; //extract method
        double tax = subtotal * 0.1; //introduce const
        double totalBeforeCharge = subtotal + tax;
        double chargeAmount = totalBeforeCharge * SERVICE_CHARGE;
        double finalTotal = totalBeforeCharge + chargeAmount;

        stockQuantity -= quantity;

        System.out.println("--- Receipt ---");
        System.out.println("Item: " + cakeName);
        System.out.println("Qty: " + quantity);
        System.out.println("Subtotal: $" + subtotal);
        System.out.println("Tax (10%): $" + tax);
        System.out.println("Service Charge (5%): $" + chargeAmount);
        System.out.println("FINAL TOTAL: $" + finalTotal);
        System.out.println("Remaining Stock: " + stockQuantity);
    }

    public void displayStock() {
        System.out.println(cakeName + " current stock: " + stockQuantity);
    }

    public static void main(String[] args) {
        PatisseriePlain cake = new PatisseriePlain();
        cake.cakeName = "Red Velvet";
        cake.basePrice = 25.0;
        cake.stockQuantity = 20;

        Scanner scanner = new Scanner(System.in);

        cake.displayStock();
        System.out.println("Enter quantity to purchase:");

        int purchaseQty = scanner.nextInt();

        cake.processSale(purchaseQty);

        cake.displayStock();

        scanner.close();
    }
}