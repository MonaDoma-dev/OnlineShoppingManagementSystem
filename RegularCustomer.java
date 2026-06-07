public class RegularCustomer extends Customer{

    public RegularCustomer (int customerId , String customerName, double balance){
        super(customerName, customerId, balance);
    }
    @Override
    public double calculateDiscount() {
        return 0.05;
    }
}
