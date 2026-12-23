// package Lecture5;

// import java.util.ArrayList;

// public class SRP_violated {
//     public static void main(String[] args) {
//         ShoppingCart cart = new ShoppingCart();
//         cart.addProduct(new Product("Laptop", 200000));
//         cart.addProduct(new Product("Mouse", 2000));
//         cart.printInvoice();
//         cart.saveToDatabase();

//     }
// }

// //Product class representing any items of any ECommerce
// class Product {
//     int price;
//     String name;

//     public Product(String name, int price) {
//         this.name = name;
//         this.price = price;
//     }
// }

// //Violating SRP: ShoppingCart is handling multiple responsibilities
// class ShoppingCart{
//     private ArrayList<Product> products= new ArrayList<Product>();

//     public void addProduct(Product p){
//         products.add(p);
//     }
//     public ArrayList<Product> getProducts(){
//         return products;
//     }
//     //1. Calculates total price in cart
//     public double calculateTotal(){
//         double total = 0;
//         for(Product p : products){
//             total += p.price;
//         }
//         return total;
//     }
//     //2. Violating SRP - Prints invoice (Should be in a seperate class)
//     void printInvoice(){
//         for(Product p : products){
//         System.out.println(p.name + "---->  ₹" + p.price);
//         }
//     }
//     //3. Violating SRP - Saves to DB (Should be in seperate class)
//     void saveToDatabase(){
//         System.out.println("Saving shopping cart to database...");
//     }

// }