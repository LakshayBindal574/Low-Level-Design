package Lecture5.OCP;

import java.util.ArrayList;
public class OCP_violated{
    public static void main(String[] args) {
        ShoppingCart cart = new ShoppingCart();
        cart.addProduct(new Product("Laptop", 2000000));
        cart.addProduct(new Product("Mouse", 2000));
        ShoppingCartInvoicePrinter printer = new ShoppingCartInvoicePrinter(cart);
        printer.printInvoice();
        ShoppingCartStorage db = new ShoppingCartStorage(cart);
        db.saveToDatabase();
        db.saveToMongoDB();
        db.saveToFile();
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
//3. ShoppingCartStorage only responsible for saving cart to DB
class ShoppingCartStorage{
    private ShoppingCart cart;
    public ShoppingCartStorage(ShoppingCart cart){
        this.cart = cart;
    }
    void saveToDatabase(){
        System.out.println("Saving shopping cart to database ...");
    }
    void saveToMongoDB(){
        System.out.println("Saving shopping cart to MongoDB ...");
    }
    void saveToFile(){
        System.out.println("Saving shopping cart to File ...");
    }
}