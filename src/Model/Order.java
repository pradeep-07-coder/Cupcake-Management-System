package Model;

public class Order {

    private String orderId;
    private String cupcakeName;
    private String category;
    private double pricePerQuantity;
    private double total;
    private int quantity;
    private String timestamp;

    public Order(String cupcakeName, String category, int quantity) {
        this.cupcakeName = cupcakeName;
        this.category = category;
        this.quantity = quantity;
    }

    public Order(String orderId, String cupcakeName, String category, double pricePerQuantity, int quantity, double total, String timestamp) {
        this.orderId = orderId;
        this.cupcakeName = cupcakeName;
        this.category = category;
        this.pricePerQuantity = pricePerQuantity;
        this.quantity = quantity;
        this.total = total;
        this.timestamp = timestamp;
    }

    public String getOrderId() {
        return orderId;
    }

    public void setOrderId(String orderId) {
        this.orderId = orderId;
    }

    public String getCupcakeName() {
        return cupcakeName;
    }

    public void setCupcakeName(String cupcakeName) {
        this.cupcakeName = cupcakeName;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public double getPricePerQuantity() {
        return pricePerQuantity;
    }

    public void setPricePerQuantity(double pricePerQuantity) {
        this.pricePerQuantity = pricePerQuantity;
    }

    public double getTotal() {
        return total;
    }

    public void setTotal(double total) {
        this.total = total;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public String getTimestamp() {
        return timestamp;
    }

    public void setTimestamp(String timestamp) {
        this.timestamp = timestamp;
    }

}
