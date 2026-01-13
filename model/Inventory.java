package model;
import java.util.*;


public class Inventory {
    private Map<String,Product>products=new HashMap<>();

    public void addProduct(Product product){
        products.put(product.getId(),product);
    }
    public Product getProduct(String id) throws Exception{
        if(!products.containsKey(id)){
            throw new Exception("Product not found");
        }
        Product p= products.get(id);
        if(!p.isAvailable()){
            throw new Exception("Product out of stock");
        }
        return p;
    }

}
