import java.util.ArrayList;
import java.util.Scanner;

public class ShoppingSystem {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        ArrayList<product> systemProducts = new ArrayList<>();
        ArrayList<Order> orderHistory = new ArrayList<>();


        Customer currentCustomer = new RegularCustomer(10, "Mona", 20000.0);
        cart currentCart = new cart();
        Order currentOrder = null;


        systemProducts.add(new product(1, "Laptop", 15000.0, 5));
        systemProducts.add(new product(2, "Phone", 7000.0, 10));
        systemProducts.add(new product(3, "Headphones", 1500.0, 15));

        int choice;

        do {
            System.out.println("\n========== Online Shopping System ==========");
            System.out.println("1. Add Product to Store");
            System.out.println("2. Display Products");
            System.out.println("3. Search Product");
            System.out.println("4. Add Product To Cart");
            System.out.println("5. Remove Product From Cart");
            System.out.println("6. View Cart");
            System.out.println("7. Purchase Products (Apply Discount & Pay)");
            System.out.println("8. Add Balance");
            System.out.println("9. View Balance");
            System.out.println("10. Generate Invoice");
            System.out.println("11. View Order History");
            System.out.println("12. Customer Information");
            System.out.println("13. Check Potential Discounts");
            System.out.println("14. Exit");
            System.out.print("Enter Your Choice: ");

            choice = scanner.nextInt();

            switch (choice) {
                case 1: // Add Product
                    System.out.print("Enter Product ID: ");
                    int id = scanner.nextInt();
                    scanner.nextLine();
                    System.out.print("Enter Product Name: ");
                    String name = scanner.nextLine();
                    System.out.print("Enter Price: ");
                    double price = scanner.nextDouble();
                    System.out.print("Enter Quantity: ");
                    double qty = scanner.nextDouble();

                    systemProducts.add(new product(id, name, price, qty));
                    System.out.println("Product added successfully!");
                    break;

                case 2: // Display Products
                    System.out.println("\n--- Available Products ---");
                    if (systemProducts.isEmpty()) {
                        System.out.println("No products in the store!");
                    } else {
                        for (product p : systemProducts) {
                            p.displayProduct();
                        }
                    }
                    break;

                case 3: // Search Product
                    System.out.print("Enter Product ID to search: ");
                    int searchId = scanner.nextInt();
                    boolean found = false;
                    for (product p : systemProducts) {
                        if (p.getProductId() == searchId) {
                            p.displayProduct();
                            found = true;
                            break;
                        }
                    }
                    if (!found) System.out.println("Product not found!");
                    break;

                case 4: // Add Product To Cart
                    System.out.print("Enter Product ID to add to cart: ");
                    int addId = scanner.nextInt();
                    product targetProduct = null;
                    for (product p : systemProducts) {
                        if (p.getProductId() == addId) {
                            targetProduct = p;
                            break;
                        }
                    }
                    if (targetProduct != null) {
                        currentCart.addToCart(targetProduct);
                    } else {
                        System.out.println("Product ID doesn't exist!");
                    }
                    break;

                case 5: // Remove Product From Cart
                    System.out.print("Enter Product ID to remove from cart: ");
                    int removeId = scanner.nextInt();
                    product removeProduct = null;
                    for (product p : currentCart.products) {
                        if (p.getProductId() == removeId) {
                            removeProduct = p;
                            break;
                        }
                    }
                    if (removeProduct != null) {
                        currentCart.removeFromCart(removeProduct);
                    } else {
                        System.out.println("Product not found in your cart!");
                    }
                    break;

                case 6: // View Cart
                    currentCart.viewCart();
                    break;

                case 7: // Purchase Products
                    if (currentCart.products.isEmpty()) {
                        System.out.println("Your cart is empty!");
                    } else {
                        double cartTotal = currentCart.calculateTotal();


                        double discountRate = currentCustomer.calculateDiscount();
                        double finalPrice = cartTotal * (1 - discountRate);

                        System.out.println("\n--- Checkout Information ---");
                        System.out.println("Cart Total: $" + cartTotal);
                        System.out.println("Discount Applied: " + (discountRate * 100) + "%");
                        System.out.println("Final Price to Pay: $" + finalPrice);

                        if (currentCustomer.getBalance() >= finalPrice) {

                            currentOrder = new Order(currentCustomer, currentCart);
                            currentOrder.createOrder();
                            orderHistory.add(currentOrder);


                            currentCustomer.setBalance(currentCustomer.getBalance() - finalPrice);
                            System.out.println("Purchase successful! Balance updated.");


                            if (currentCustomer instanceof premiumCustomer) {
                                ((premiumCustomer) currentCustomer).applySpecialOffer();
                            }

                            currentCart.products.clear();
                        } else {
                            System.out.println("Insufficient balance! You need: $" + finalPrice);
                        }
                    }
                    break;

                case 8: // Add Balance
                    System.out.print("Enter amount to add: ");
                    double amount = scanner.nextDouble();
                    currentCustomer.addBalance(amount);
                    break;

                case 9: // View Balance
                    System.out.println("Your Current Balance is: $" + currentCustomer.getBalance());
                    break;

                case 10: // Generate Invoice
                    if (currentOrder != null) {
                        currentOrder.displayInvoice();
                    } else {
                        System.out.println("No active order found! Go to option 7 to purchase first.");
                    }
                    break;

                case 11: // View Order History
                    System.out.println("\n--- Order History ---");
                    if (orderHistory.isEmpty()) {
                        System.out.println("No previous orders.");
                    } else {
                        for (Order order : orderHistory) {
                            order.displayInvoice();
                        }
                    }
                    break;

                case 12: // Customer Information
                    System.out.println("\n--- Customer Information ---");
                    currentCustomer.displayProductInfo();
                    break;


                case 13: // Check Potential Discounts

                    if (currentOrder != null) {

                        double totalInOrder = currentOrder.getTotalPrice();

                        RegularCustomer regCustomer = new RegularCustomer(10, "Mona", totalInOrder);
                        premiumCustomer premCustomer = new premiumCustomer(11, "Ahmed", totalInOrder);

                        System.out.println("\n--- Customer Account Details & Discounts ---");
                        System.out.println("Current Order Total: $" + totalInOrder);
                        System.out.println("--------------------------------------------");

                        double regDiscount = regCustomer.calculateDiscount();
                        double regFinalPrice = regCustomer.getBalance() * (1 - regDiscount);
                        System.out.println("Customer Type: Regular");
                        System.out.println("Customer Name: " + regCustomer.getCustomerName());
                        System.out.println("Discount Rate: " + (regDiscount * 100) + "%");
                        System.out.println("Final Price After Discount: $" + regFinalPrice);

                        System.out.println("--------------------------------------------");


                        double premDiscount = premCustomer.calculateDiscount();
                        double premFinalPrice = premCustomer.getBalance() * (1 - premDiscount);
                        System.out.println("Customer Type: Premium");
                        System.out.println("Customer Name: " + premCustomer.getCustomerName());
                        System.out.println("Discount Rate: " + (premDiscount * 100) + "%");
                        System.out.println("Final Price After Discount: $" + premFinalPrice);


                        premCustomer.applySpecialOffer();

                    } else {

                        System.out.println("No active order found! Please purchase products first (Option 7) to see discounts.");
                    }
                    break;
                case 14:
                    System.out.println("Exiting System...");
                    break;

                default:
                    System.out.println("Invalid choice!");
            }
        } while (choice != 14);

        scanner.close();
    }
}