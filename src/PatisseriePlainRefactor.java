import java.util.Scanner;

/**
 * Program toko kue dengan nama toko Patissserie plain
 * terdapat perhitungan subtotal, pajak, dan service charge
 */

class PatisseriePlainRefactor {

    public static final double DOUBLE1 = 0.1;
    private String cakeName; //encapsulate
    private double basePrice;
    private int stockQuantity;

    public static final double DOUBLE = 0.05; //introduce const
    public static final double SERVICE_CHARGE = DOUBLE;

    /**
     * Proses transaksi penjualan dengan validasi stok, menghitung total, mencetak struk
     * dan mengurangi stok
     * @param quantity jumlah kue yang ingin dibeli
     */

    public void processSale(int quantity) {
        if (quantity > getStockQuantity()) {
            System.err.println("Stock not enough! Available: " + getStockQuantity());
            return;
        }

        Result result = getResult(quantity);

        setStockQuantity(getStockQuantity() - quantity);

        System.out.println("--- Receipt ---");
        System.out.println("Item: " + getCakeName());
        System.out.println("Qty: " + quantity);
        System.out.println("Subtotal: $" + result.subtotal());
        System.out.println("Tax (10%): $" + result.tax());
        System.out.println("Service Charge (5%): $" + result.chargeAmount());
        System.out.println("FINAL TOTAL: $" + result.finalTotal());
        System.out.println("Remaining Stock: " + getStockQuantity());
    }

    /**
     * Tempat perhitungan harga seperti subtotal, pajak, dan total akhir
     * @param quantity Jumlah kue yang dipesan
     * @return Objek result yang berisi detail perhitungan
     */

    private Result getResult(int quantity) {
        double subtotal = getBasePrice() * quantity;
        double tax = subtotal * DOUBLE1;
        double totalBeforeCharge = subtotal + tax;
        double chargeAmount = totalBeforeCharge * SERVICE_CHARGE;
        double finalTotal = totalBeforeCharge + chargeAmount;
        Result result = new Result(subtotal, tax, chargeAmount, finalTotal);
        return result;
    }

    /**
     *  Menyimpan hasil perhitungan transaksi
     * @param subtotal total harga sebelum pajak
     * @param tax jumlah pajak yang dikenakan
     * @param chargeAmount jumlah service charge yang dikenakan
     * @param finalTotal total harga akhir
     */

    private record Result(double subtotal, double tax, double chargeAmount, double finalTotal) {
    }

    /**
     * menampilkan stok kue yang tersedia
     */
    public void displayStok() { //rename
        System.out.println(getCakeName() + " current stock: " + getStockQuantity());
    }

    /**
     * method utama untuk menjalankan program
     * @param args
     */
    public static void main(String[] args) {
        PatisseriePlainRefactor cake = new PatisseriePlainRefactor();
        cake.cakeName = "Red Velvet";
        cake.basePrice = 25.0;
        cake.stockQuantity = 20;


        cake.displayStok();
        System.out.println("Enter quantity to purchase:");

        int purchaseQty = new Scanner(System.in).nextInt();

        cake.processSale(purchaseQty);

        cake.displayStok();

        new Scanner(System.in).close();//inline variable
    }

    public String getCakeName() {
        return cakeName;
    }

    public void setCakeName(String cakeName) {
        this.cakeName = cakeName;
    }

    public double getBasePrice() {
        return basePrice;
    }

    public void setBasePrice(double basePrice) {
        this.basePrice = basePrice;
    }

    public int getStockQuantity() {
        return stockQuantity;
    }

    public void setStockQuantity(int stockQuantity) {
        this.stockQuantity = stockQuantity;
    }
}
