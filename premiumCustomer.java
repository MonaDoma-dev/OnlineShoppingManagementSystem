public class premiumCustomer extends Customer {
    public premiumCustomer(int customerId, String customerName, double balance) {
        super(customerName, customerId, balance);
    }

    @Override
    public double calculateDiscount() {
        return 0.15;
    }

    public void applySpecialOffer() {
        System.out.println("Congratulation! you have recieved a special offer : free shipping and a gift with your order.");
    }
}
