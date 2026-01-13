import model.Inventory;
import model.Product;
import payment.CoinPayment;
import payment.Payment;
import payment.PaymentProcessor;


public class Main {
    public static void main(String[] args) {
        Inventory inventory = new Inventory();
        inventory.addProduct(new Product("A1", "Chips", 20.00, 5));
        inventory.addProduct(new Product("B1", "Soda", 30.00, 2));

        VendingMachine machine = new VendingMachine(inventory);

       
        Payment coin = new CoinPayment(10.00);
        PaymentProcessor coinProcessor = new PaymentProcessor(coin);
        machine.buyProduct("A1", coinProcessor);

    
    }
}
