import java.util.*;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Customer customer = new Customer("C1", "User");

        // Restaurants
        Restaurant r1 = new Restaurant("R1", "A2B", "Veg", 4.2, 2);
        Restaurant r2 = new Restaurant("R2", "KFC", "FastFood", 4.0, 5);
        Restaurant r3 = new Restaurant("R3", "Dominos", "Pizza", 4.3, 10);
        Restaurant r4 = new Restaurant("R4", "SS Biryani", "Biryani", 4.5, 7);
        Restaurant r5 = new Restaurant("R5", "Mess", "South", 3.8, 16);

        r1.addMenuItem(new MenuItem("M1","Idli",40,"BF",10));
        r1.addMenuItem(new MenuItem("M2","Dosa",60,"BF",10));
        r2.addMenuItem(new MenuItem("M3","Burger",120,"FF",10));
        r3.addMenuItem(new MenuItem("M4","Pizza",300,"FF",10));
        r4.addMenuItem(new MenuItem("M5","Biryani",250,"Main",10));

        List<Restaurant> restaurants = Arrays.asList(r1,r2,r3,r4,r5);

        List<DeliveryPartner> partners = new ArrayList<>();
        partners.add(new DeliveryPartner("P1","Arun","999","Area1"));
        partners.add(new DeliveryPartner("P2","Vijay","888","Area2"));

        Order currentOrder = null;

        while(true) {
            System.out.println("\n========== FOOD DELIVERY SYSTEM ==========");
            System.out.println("1. Place Order");
            System.out.println("2. View Order");
            System.out.println("3. Cancel Order");
            System.out.println("4. Exit");
            System.out.print("Enter your choice: ");

            int ch = sc.nextInt();

            switch(ch) {

                case 1:
                    System.out.println("\n--- Available Restaurants ---");
                    for (Restaurant r: restaurants)
                        System.out.println(r.restaurantId+" | "+r.name+" | "+r.cuisine+" | Distance: "+r.distance+" km");

                    System.out.print("\nEnter Restaurant ID: ");
                    String rid = sc.next();

                    Restaurant sel = null;
                    for (Restaurant r: restaurants)
                        if (r.restaurantId.equals(rid)) sel = r;

                    if (sel == null) {
                        System.out.println("Invalid Restaurant ID!");
                        break;
                    }

                    if (sel.distance > 15) {
                        System.out.println("❌ Not serviceable (Distance > 15km)");
                        break;
                    }

                    sel.showMenu();

                    currentOrder = new Order("O1", customer, sel);

                    while(true) {
                        System.out.print("\nEnter Item ID to add (0 to stop): ");
                        String iid = sc.next();
                        if (iid.equals("0")) break;

                        MenuItem m = sel.getItem(iid);
                        if (m != null) {
                            System.out.print("Enter quantity: ");
                            int q = sc.nextInt();
                            currentOrder.addItem(m,q);
                        } else {
                            System.out.println("Invalid Item ID!");
                        }
                    }

                    double d = sel.distance, delivery=0;

                    if (d<=3)
                        delivery = currentOrder.totalAmt>299?0:20;
                    else if (d<=8)
                        delivery = 35+(d*5);
                    else
                        delivery = 50+(d*7);

                    System.out.println("\nDelivery Charge: Rs."+delivery);
                    currentOrder.totalAmt += delivery;

                    currentOrder.place();
                    currentOrder.assignPartner(partners);

                    break;

                case 2:
                    System.out.println("\n--- Order Details ---");
                    if (currentOrder!=null) currentOrder.show();
                    else System.out.println("No active order found!");
                    break;

                case 3:
                    if (currentOrder!=null) {
                        currentOrder.cancel();
                        currentOrder = null;
                    } else {
                        System.out.println("No order to cancel!");
                    }
                    break;

                case 4:
                    System.out.println("Thank you for using the system!");
                    return;

                default:
                    System.out.println("Invalid choice! Try again.");
            }
        }
    }
}