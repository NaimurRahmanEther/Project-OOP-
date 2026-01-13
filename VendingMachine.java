import model.Inventory;
import model.Product;
import model.Transaction;
import payment.PaymentProcessor;
public class VendingMachine {
    private Inventory inventory;

    public VendingMachine(Inventory inventory) {
        this.inventory = inventory;
    }

    public void buyProduct(String productId, PaymentProcessor processor) {
        try {
            Product product = inventory.getProduct(productId);
            System.out.println("Selected: " + product.getName() + " Price: ₹" + product.getPrice());

            Transaction transaction = new Transaction(product);
            processor.processPayment(product.getPrice());
           
           

            transaction.complete();
    
            System.out.println("Product dispensed successfully");

         

         


        } catch (Exception e) {
            System.out.println("Purchase failed: " + e.getMessage());
        }
    }
}
