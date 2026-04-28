import java.util.*;

class Restaurant {
    String restaurantId;
    String name;
    String cuisine;
    List<MenuItem> menu;
    double rating;
    boolean isOpen;
    double distance;

    public Restaurant(String id, String name, String cuisine, double rating, double distance) {
        this.restaurantId = id;
        this.name = name;
        this.cuisine = cuisine;
        this.rating = rating;
        this.distance = distance;
        this.isOpen = true;
        menu = new ArrayList<>();
    }

    public void addMenuItem(MenuItem item) {
        menu.add(item);
    }

    public void showMenu() {
        System.out.println("\nMenu of " + name);
        for (MenuItem m : menu) {
            if (m.isAvailable)
                m.display();
        }
    }

    public MenuItem getItem(String id) {
        for (MenuItem m : menu) {
            if (m.itemId.equals(id) && m.isAvailable)
                return m;
        }
        return null;
    }

    public boolean acceptOrder() {
        System.out.println("Restaurant accepted order");
        return true;
    }

    public void rejectOrder() {
        System.out.println("Restaurant rejected order");
    }
}