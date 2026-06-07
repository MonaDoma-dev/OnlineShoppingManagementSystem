abstract public class Customer {
    private int customerId;
    private String customerName;
    private double balance;

    public Customer(String customerName, int customerId, double balance) {
        this.customerName = customerName;
        this.customerId = customerId;
        this.balance = balance;
    }

    public int getCustomerId() {
        return customerId;
    }

    public void setCustomerId(int customerId) {
        this.customerId = customerId;
    }

    public String getCustomerName() {
        return customerName;
    }

    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }

    public double getBalance() {
        return balance;
    }

    public void setBalance(double balance) {
        this.balance = balance;
    }

    public void addBalance(double amount) {
        if (amount > 0) {


            this.balance += amount;
            System.out.println("balance is successfully added : " + this.balance);
        } else {
            System.out.println("amount is less than 0");
        }

    }
    public void displayProductInfo(){
        System.out.println("Customer Id : "+ this.customerId);
        System.out.println("Customer Name :"+ this.customerName);
        System.out.println("balance is : "+ this.balance);
    }
    public abstract double calculateDiscount();
}
