class MenuItem {
    String itemId;
    String name;
    double price;
    String category;
    boolean isAvailable;
    int quantity;

    public MenuItem(String itemId, String name, double price, String category, int quantity) {
        this.itemId = itemId;
        this.name = name;
        this.price = price;
        this.category = category;
        this.quantity = quantity;
        this.isAvailable = true;
    }

    public void updatePrice(double newPrice) {
        this.price = newPrice;
        System.out.println("Price updated for " + name);
    }

    public void makeUnavailable() {
        isAvailable = false;
        System.out.println(name + " is unavailable");
    }

    public void display() {
        System.out.println(itemId + " | " + name + " | Rs." + price + " | Qty: " + quantity);
    }
}