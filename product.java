public class product {
    private int productId;
    private String productName;
    private double price;
    private double quantity;

    public product(int productId, String productName, double price, double quantity) {
        this.productId = productId;
        this.productName = productName;
        this.price = price;
        this.quantity = quantity;
    }

    public int getProductId() {
        return productId;
    }

    public void setProductId(int productId) {
        this.productId = productId;
    }

    public String getProductName() {
        return productName;
    }

    public void setProductName(String productName) {
        this.productName = productName;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public double getQuantity() {
        return quantity;
    }

    public void setQuantity(double quantity) {
        this.quantity = quantity;
    }
    public void displayProduct(){
        System.out.println("product Id : " + this.productId);
        System.out.println("product Name : " + this.productName);
        System.out.println("product price : " + this.price);
        System.out.println("product quantity : " + this.quantity);
    }
    public void updateQuantity(double newQuantity){
        this.quantity += newQuantity;
    }
}
