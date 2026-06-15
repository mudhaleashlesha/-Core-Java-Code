package Abstract;

abstract class Shop {
    abstract void checkStock();
    abstract void processPayment();
    abstract void updateInventory();
    abstract void generateInvoice();
}


class ShopApp extends Shop {

    double amount = 1000;      // Product amount
    double gst = amount * 0.18; // 18% GST
    double total = amount + gst;


    void checkStock() {
        System.out.println("Stock Available: Yes");
    }


    void processPayment() {
        System.out.println("Payment of Rs :" + total + "   Processed Successfully");
    }


    void updateInventory() {
        System.out.println("Inventory Updated");
    }


    void generateInvoice() {
        System.out.println("\n----- INVOICE -----");
        System.out.println("Product Amount : Rs." + amount);
        System.out.println("GST (18%)      : Rs." + gst);
        System.out.println("Total Amount   : Rs." + total);
    }


    public static void main(String[] args) {

        ShopApp app = new ShopApp();

        app.checkStock();
        app.processPayment();
        app.updateInventory();
        app.generateInvoice();
    }
}