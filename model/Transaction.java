package model;
public class Transaction {
    private Product product;
    private String status;

    public Transaction(Product product) {
        this.product = product;
        this.status = "PENDING";
    }

    public void complete() {
        
        status = "SUCCESS";
    }

    public void refund() {
        
        status = "REFUNDED";
        System.out.println("Money refunded");
    }
}
