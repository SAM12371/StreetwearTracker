public class Item {
    private String name;
    private String brand;
    private String category; // e.g., Sneaker, Hoodie, Accessory
    private double price;

    public Item(String name, String brand, String category, double price) {
        this.name = name;
        this.brand = brand;
        this.category = category;
        this.price = price;
    }

    public double getPrice() {
        return price;
    }

    @Override
    public String toString() {
        return String.format("[%s] %s %s - $%.2f", category, brand, name, price);
    }
}

