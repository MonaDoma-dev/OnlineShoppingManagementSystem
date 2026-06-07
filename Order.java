import java.util.ArrayList;

public class Order {

    private static int idCounter = 1;
    private  int orderId;
    private  Customer customer;
    private  ArrayList<product> purchasedItems;
    private  double totalPrice;
    public Order(Customer customer, cart customerCart) {
        this.orderId = idCounter++;
        this.customer = customer;
        this.purchasedItems = new ArrayList<>(customerCart.products);
        this.totalPrice = customerCart.calculateTotal();
    }

    public void createOrder() {
        System.out.println("Order #" + orderId + " has been successfully created for " + customer.getCustomerName() + "!");
    }

    public void displayInvoice() {
        System.out.println("======= INVOICE =======");
        System.out.println("Order ID: " + orderId);
        System.out.println("Customer Name: " + customer.getCustomerName());
        System.out.println("-----------------------");
        System.out.println("Items Purchased:");

        for (product p : purchasedItems) {
            System.out.println("- " + p.getProductName() + " | Price: " + p.getPrice());
        }

        System.out.println("-----------------------");
        System.out.println("Total Amount: " + totalPrice);
        System.out.println("=======================\n");
    }


    public int getOrderId() {
        return orderId; }
    public Customer getCustomer() {
        return customer; }
    public ArrayList<product> getPurchasedItems() {
        return purchasedItems; }
    public double getTotalPrice() {
        return totalPrice; }



}
