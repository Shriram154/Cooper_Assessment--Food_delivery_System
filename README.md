# Food Delivery System (Java)

## Problem Description

This project implements a console-based food delivery system using Java and object-oriented programming. The application simulates a basic version of an online food ordering platform where a customer can browse restaurants, select menu items, place an order, and manage that order. The system follows a structured approach by defining separate classes for each entity involved in the process.

The main objective is to design a system that reflects real-world behavior such as restaurant selection, order placement, delivery charge calculation based on distance, and handling order cancellation.

---

## System Requirements

The system consists of multiple classes, each representing a real-world component.

The Restaurant class stores details such as restaurant ID, name, cuisine type, menu items, rating, and whether the restaurant is open. It provides functionality to add or remove menu items and to accept or reject orders.

The MenuItem class represents individual food items. It contains attributes like item ID, name, price, category, availability, and quantity. It also supports updating price and marking items as unavailable.

The Order class manages order-related details such as order ID, customer, restaurant, selected items, order status, and total amount. It includes methods to place and cancel an order. When an order is cancelled, the quantities of items are restored.

The DeliveryPartner class represents delivery personnel. It includes attributes such as partner ID, name, phone number, availability status, rating, and location. It provides functionality to accept and complete deliveries.

The Rating class is used to record ratings for restaurants and delivery partners. It validates the rating value and updates the respective entity.

---

## Constraints and Conditions

The customer is assumed to always be active and can select a restaurant using its ID. Five restaurants are created in the system with predefined menu items, prices, and quantities.

Delivery charges are calculated based on distance. For distances between 0 and 3 kilometers, a base charge of 20 is applied, and delivery becomes free if the order amount exceeds 299. For distances between 3 and 8 kilometers, the charge is 35 plus 5 per kilometer. For distances between 8 and 15 kilometers, the charge is 50 plus 7 per kilometer. If the distance exceeds 15 kilometers, the restaurant is considered not serviceable.

Each entity uses a simple ID format such as R1 for restaurants, O1 for orders, C1 for customers, and P1 for delivery partners.

If an order is cancelled, the process ends, and the user must place a new order. The system ensures that item quantities are restored when cancellation happens.

---

## Implementation Details

The program is menu-driven and runs in the console. The user is presented with options to place an order, view the current order, cancel an order, or exit the application.

When placing an order, the system displays available restaurants. After selecting a restaurant, the user can view its menu and add items by specifying item ID and quantity. The system checks availability and updates quantities accordingly.

Once item selection is complete, the delivery charge is calculated based on distance, and the total amount is updated. The order is then placed, and a delivery partner is assigned automatically based on availability.

The user can view the order details at any time. If the order is cancelled, all changes are reverted, and the system allows the user to start again.

---

## Object-Oriented Concepts Used

The system uses inheritance by defining a base class for common attributes and extending it for specific roles such as customer and delivery partner.

Polymorphism is demonstrated through method overriding, where different classes provide their own implementation of common methods such as displaying details or submitting ratings.

Encapsulation is maintained by grouping data and related methods within classes. The design separates responsibilities clearly across different components.

---

## Sample Execution

The program starts by displaying a menu with options. The user selects the option to place an order, chooses a restaurant, and views the menu. After adding items, the system calculates the delivery charge and confirms the order. A delivery partner is assigned, and the order status is updated.

The user can then choose to view the order details or cancel the order. If cancelled, the system restores item quantities and resets the state.

The program continues until the user chooses to exit.

---

## Project Structure

food_delivery_system/
src/
MenuItem.java
Restaurant.java
OrderSystem.java
Main.java
README.md
output.txt
.gitignore

---

## How to Run

Open the project in any Java IDE such as IntelliJ IDEA. Compile and run the Main class. Use the console to interact with the system by entering the required inputs.

---

## Conclusion

This project demonstrates a structured implementation of a food delivery system using Java. It focuses on applying object-oriented principles while handling real-world constraints such as delivery distance, order management, and system validation.
