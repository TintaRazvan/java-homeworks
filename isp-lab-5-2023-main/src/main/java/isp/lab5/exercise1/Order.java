package isp.lab5.exercise1;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;


public class Order {
    private String orderId;
    private LocalDateTime date;
    private double totalPrice;
    private Customer customer;
    private List<Product> products;

    public Order(String orderId,Customer customer){
        this.orderId=orderId;
        this.customer=customer;
        this.products=new ArrayList<>();
        this.date=LocalDateTime.now();
        this.totalPrice=0.0;
    }
    public String getOrderId() {
        return orderId;
    }
    public void setOrderId(String orderId) {
        this.orderId = orderId;
    }
    public LocalDateTime getDate() {
        return date;
    }
    public void setDate(LocalDateTime date) {
        this.date = date;
    }
    public double getTotalPrice() {
        return totalPrice;
    }
    public void setTotalPrice(double totalPrice) {
        this.totalPrice = totalPrice;
    }
    public Customer getCustomer() {
        return customer;
    }
    public void setCustomer(Customer customer) {
        this.customer = customer;
    }
    public List<Product> getProducts() {
        return products;
    }
    public void setProducts(List<Product> products) {
        this.products = products;
    }
    public void calculateTotalPrice(){
        this.totalPrice=products.stream().mapToDouble(Product::getPrice).sum();

    }
    public void addProduct(Product product){
        this.products.add(product);
        calculateTotalPrice();
    }
    public void removeProduct(Product product){
        this.products.remove(product);
        calculateTotalPrice();
    }

    @Override
    public String toString() {
        return "Order[orderId=" + orderId + ", date=" + date +
                ", totalPrice=" + totalPrice + ", customer=" + customer +
                ", products=" + products + "]";
    }
}
