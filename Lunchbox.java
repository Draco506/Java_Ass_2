public class Lunchbox {
    private String customerName;
    private String mainItem; // pizza, sandwich, soup, pasta, burger
    private int quantity; // 1 or 2
    private double price; // e.g., $39.99 per lunch
    private boolean isDelivered; // default false
    private String dessert; // optional free dessert

    // Default constructor
    public Lunchbox() {
        this.isDelivered = false;
    }

    // Parameterized constructor
    public Lunchbox(String customerName, String mainItem, int quantity, double price) {
        this.customerName = customerName;
        this.mainItem = mainItem;
        this.quantity = quantity;
        this.price = price;
        this.isDelivered = false;
    }

    // Getters
    public String getCustomerName() {
        return customerName;
    }

    public String getMainItem() {
        return mainItem;
    }

    public int getQuantity() {
        return quantity;
    }

    public double getPrice() {
        return price;
    }

    public boolean isDelivered() {
        return isDelivered;
    }

    // Setters
    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }

    public void setMainItem(String mainItem) {
        this.mainItem = mainItem;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public void setDelivered(boolean delivered) {
        isDelivered = delivered;
    }

    public String getDessert() {
        return dessert;
    }

    public void setDessert(String dessert) {
        this.dessert = dessert;
    }

    // Mark as delivered
    public void markDelivered() {
        this.isDelivered = true;
    }

    // Display order details
    public void displayOrder() {
        System.out.println("Order Details:");
        System.out.println("Customer Name: " + customerName);
        System.out.println("Main Item: " + mainItem);
        System.out.println("Quantity: " + quantity);
        System.out.println("Price per item: $" + price);
        System.out.println("Total Cost: $" + (price * quantity));
        System.out.println("Delivered: " + (isDelivered ? "Yes" : "No"));
        if (dessert != null) {
            System.out.println("Free Dessert: " + dessert);
        }
    }

    // toString method
    @Override
    public String toString() {
        return "Lunchbox{" +
                "customerName='" + customerName + '\'' +
                ", mainItem='" + mainItem + '\'' +
                ", quantity=" + quantity +
                ", price=" + price +
                ", isDelivered=" + isDelivered +
                ", dessert='" + dessert + '\'' +
                '}';
    }
}