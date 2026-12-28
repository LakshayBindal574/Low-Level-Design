package Lecture9;

// This design is for a single factory if we have many frachises then we have to make out Factory Class interface and define its function for different frachises
// public class SimpleFactory {
//     public static void main(String[] args) {
//         String type = "Standard";
//         BurgerFactory myBurgerFactory = new BurgerFactory();
//         Burger burger = myBurgerFactory.createBurger(type);
//         burger.prepare();
//     }
// }
// interface Burger{
//     void prepare();
// }
// class BasicBurger implements Burger{
//     public void prepare(){
//         System.out.println("Preparing Basic Burger with bun, patty, and ketchup!");
//     }
// }
// class StandardBurger implements Burger{
//     public void prepare(){
//         System.out.println("Preparing Standard Burger with bun, patty, cheese, and lettuce!");
//     }
// }
// class PremiumBurger implements Burger{
//     public void prepare(){
//         System.out.println("Preparing Premium Burger with gourmet bun, premium patty, cheese, lettuce, and secret sauce!");
//     }
// }
// class BurgerFactory {

//     public Burger createBurger(String type) {
//         if (type == null) {
//             return null;
//         }
//         if (type.equalsIgnoreCase("basic")) {
//             return new BasicBurger();
//         }
//         else if (type.equalsIgnoreCase("standard")) {
//             return new StandardBurger();
//         }
//         else if (type.equalsIgnoreCase("premium")) {
//             return new PremiumBurger();
//         }
//         return null;
//     }
// }
public class SimpleFactory{
    public static void main(String[] args) {
        String type = "basic";

        BurgerFactory myFactory = new SinghBurger();
        Burger burger = myFactory.createBurger(type);

        if (burger != null) {
            burger.prepare();
        }
    }
}
// Product Interface and subclasses
interface Burger {
    void prepare();
}

class BasicBurger implements Burger{
    public void prepare(){
        System.out.println("Preparing Basic Burger with bun, patty, and ketchup!");
    }
}
class StandardBurger implements Burger{
    public void prepare(){
        System.out.println("Preparing Standard Burger with bun, patty, cheese, and lettuce!");
    }
}
class PremiumBurger implements Burger{
    public void prepare(){
        System.out.println("Preparing Premium Burger with gourmet bun, premium patty, cheese, lettuce, and secret sauce!");
    }
}
class BasicWheatBurger implements Burger {
    public void prepare() {
        System.out.println("Preparing Basic Wheat Burger with bun, patty, and ketchup!");
    }
}

class StandardWheatBurger implements Burger {
    public void prepare() {
        System.out.println("Preparing Standard Wheat Burger with bun, patty, cheese, and lettuce!");
    }
}

class PremiumWheatBurger implements Burger {
    public void prepare() {
        System.out.println("Preparing Premium Wheat Burger with gourmet bun, premium patty, cheese, lettuce, and secret sauce!");
    }
}
interface BurgerFactory{
    public Burger createBurger(String type);
}

class SinghBurger implements BurgerFactory {
    public Burger createBurger(String type) {
        if (type.equalsIgnoreCase("basic")) {
            return new BasicBurger();
        } else if (type.equalsIgnoreCase("standard")) {
            return new StandardBurger();
        } else if (type.equalsIgnoreCase("premium")) {
            return new PremiumBurger();
        } else {
            System.out.println("Invalid burger type!");
            return null;
        }
    }
}

class KingBurger implements BurgerFactory {
    public Burger createBurger(String type) {
        if (type.equalsIgnoreCase("basic")) {
            return new BasicWheatBurger();
        } else if (type.equalsIgnoreCase("standard")) {
            return new StandardWheatBurger();
        } else if (type.equalsIgnoreCase("premium")) {
            return new PremiumWheatBurger();
        } else {
            System.out.println("Invalid burger type!");
            return null;
        }
    }
}