package payment;

public class CoinPayment implements Payment {
    
       private double balance;
    public CoinPayment(double initialBalance) {
        this.balance = initialBalance;
    }
    @Override
    public void pay(double amount) throws Exception {
        if(balance < amount) {
            throw new Exception("Insufficient balance in coin payment.");
        }   
        double change= balance - amount;
        System.out.println("Payment of "+ amount + " successful using coins. Change returned: " + change);
}
}