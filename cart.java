import java.util.ArrayList;

public class cart {
     ArrayList<product> products;

    public cart() {


        this.products = new ArrayList<product>();
    }

    public void addToCart(product p) {
        products.add(p);
        System.out.println("Product (" + p.getProductName() + ") added to cart successfully");

    }

    public void removeFromCart(product p) {
        if (products.contains(p)) {
            products.remove(p);
            System.out.println("Product (" + p.getProductName() + ") removed from cart successfully");
        } else {
            System.out.println("Product is not in the cart already");
        }
    }

    public void viewCart() {
        if (products.isEmpty()) {
            System.out.println("cart is Empty now");
            return;
        }
        System.out.println(".......Your cart Items...... ");
        for (product p : products) {
            System.out.println("Name :" + p.getProductName() + " / Price : " + p.getPrice());
        }

    }

    public double calculateTotal() {
        double total = 0;
        for (product p : products) {
            total += p.getPrice();
        }

        return total;
    }
}

