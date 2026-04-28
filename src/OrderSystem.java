import java.util.*;

class Person {
    String id;
    String name;

    public Person(String id, String name) {
        this.id = id;
        this.name = name;
    }

    public void display() {
        System.out.println("ID: " + id + " Name: " + name);
    }
}

class Customer extends Person {
    public Customer(String id, String name) {
        super(id, name);
    }
}

class DeliveryPartner extends Person {
    String phone;
    boolean isAvailable;
    double rating;
    String location;

    public DeliveryPartner(String id, String name, String phone, String location) {
        super(id, name);
        this.phone = phone;
        this.location = location;
        this.isAvailable = true;
        this.rating = 4.0;
    }

    @Override
    public void display() {
        System.out.println("Partner: " + name + " Rating: " + rating + " Available: " + isAvailable);
    }

    public void acceptDelivery() {
        isAvailable = false;
        System.out.println(name + " accepted delivery");
    }

    public void markDelivered() {
        isAvailable = true;
        System.out.println(name + " delivered order");
    }
}

// POLYMORPHISM
class Rating {
    String ratingId;
    double value;

    public Rating(String id, double value) {
        this.ratingId = id;
        this.value = value;
    }

    public boolean validate() {
        return value >= 1 && value <= 5;
    }

    public void submit() {
        System.out.println("Rating submitted");
    }
}

class RestaurantRating extends Rating {
    Restaurant restaurant;

    public RestaurantRating(String id, double value, Restaurant r) {
        super(id, value);
        this.restaurant = r;
    }

    @Override
    public void submit() {
        if (validate()) {
            restaurant.rating = (restaurant.rating + value) / 2;
            System.out.println("Restaurant rating updated");
        } else {
            System.out.println("Invalid rating");
        }
    }
}

class PartnerRating extends Rating {
    DeliveryPartner partner;

    public PartnerRating(String id, double value, DeliveryPartner p) {
        super(id, value);
        this.partner = p;
    }

    @Override
    public void submit() {
        if (validate()) {
            partner.rating = (partner.rating + value) / 2;
            System.out.println("Partner rating updated");
        } else {
            System.out.println("Invalid rating");
        }
    }
}

class Order {
    String orderId;
    Customer customer;
    Restaurant restaurant;
    DeliveryPartner partner;
    List<MenuItem> items = new ArrayList<>();
    String status;
    double totalAmt;

    public Order(String id, Customer c, Restaurant r) {
        this.orderId = id;
        this.customer = c;
        this.restaurant = r;
        this.status = "CREATED";
    }

    public void addItem(MenuItem m, int qty) {
        if (m.quantity >= qty) {
            items.add(m);
            m.quantity -= qty;
            totalAmt += m.price * qty;
            System.out.println("Added " + m.name);
        } else {
            System.out.println("Not enough stock");
        }
    }

    public void assignPartner(List<DeliveryPartner> partners) {
        for (DeliveryPartner p : partners) {
            if (p.isAvailable) {
                partner = p;
                p.acceptDelivery();
                System.out.println("Partner assigned: " + p.name);
                return;
            }
        }
        System.out.println("No partner available");
    }

    public void place() {
        if (restaurant.acceptOrder()) {
            status = "PLACED";
            System.out.println("Order placed successfully");
        }
    }

    public void cancel() {
        System.out.println("Cancelling order...");
        for (MenuItem m : items) {
            m.quantity += 1;
        }
        status = "CANCELLED";
        System.out.println("Order cancelled. Retry again.");
    }

    public void show() {
        System.out.println("\nOrder ID: " + orderId);
        System.out.println("Status: " + status);
        for (MenuItem m : items) {
            System.out.println(m.name + " - Rs." + m.price);
        }
        System.out.println("Total: Rs." + totalAmt);
    }
}