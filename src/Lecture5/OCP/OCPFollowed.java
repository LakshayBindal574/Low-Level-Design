package Lecture5.OCP;

import java.util.ArrayList;

public class OCP_Followed {
    public static void main(String[] args) {
         ShoppingCart cart = new ShoppingCart();
        cart.addProduct(new Product("Laptop", 50000));
        cart.addProduct(new Product("Mouse", 2000));

        ShoppingCartInvoicePrinter printer = new ShoppingCartInvoicePrinter(cart);
        printer.printInvoice();

        Persistence db    = new SQLPersistence();
        Persistence mongo = new MongoPersistence();
        Persistence file  = new FilePersistence();

        db.save(cart);    // Save to SQL database
        mongo.save(cart); // Save to MongoDB
        file.save(cart);  // Save to File
    }
}

//Product class representing any items of any ECommerce
class Product {
    int price;
    String name;

    public Product(String name, int price) {
        this.name = name;
        this.price = price;
    }
}

//ShoppingCart only responsible for Cart related business logic
class ShoppingCart{
    private ArrayList<Product> products= new ArrayList<Product>();

    public void addProduct(Product p){
        products.add(p);
    }
    public ArrayList<Product> getProducts(){
        return products;
    }
    //1. Calculates total price in cart
    public double calculateTotal(){
        double total = 0;
        for(Product p : products){
            total += p.price;
        }
        return total;
    }
}
//2. ShpooingCartInvoicePrinter: Only responsible for printing invoices
class ShoppingCartInvoicePrinter{
    private ShoppingCart cart;

    public ShoppingCartInvoicePrinter(ShoppingCart cart) {
        this.cart = cart;
    }
    
    void printInvoice(){
        System.out.println("Shoping Cart Invoice: ");
        for(Product p : cart.getProducts()){
        System.out.println(p.name + "   ---->  ₹" + p.price);
        }
        System.out.println("Total   ----->    ₹" + cart.calculateTotal());
    }
}
//3. Persistence Interface
interface Persistence{
    public void save(ShoppingCart cart);
}

class SQLPersistence implements Persistence {
    @Override
    public  void save(ShoppingCart cart){
        System.out.println("Saving shopping cart to SQL DB...");
    }
}

class MongoPersistence implements Persistence {
    @Override
    public void save(ShoppingCart cart) {
        System.out.println("Saving shopping cart to MongoDB...");
    }
}

class FilePersistence implements Persistence {
    @Override
    public void save(ShoppingCart cart) {
        System.out.println("Saving shopping cart to a file...");
    }
}