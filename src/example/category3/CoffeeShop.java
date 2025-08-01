package example.category3;

import java.util.ArrayList;
import java.util.List;

public class CoffeeShop {
    /*
        Write a class called CoffeeShop, which has three instance variables:

        name : a string (basically, of the shop)
        menu : an array of items (of type MenuItem), with each item containing the item (name of the item), type (whether a food or a drink) and price.
        orders : an empty array

        and seven methods:

        addOrder: adds the name of the item to the end of the orders array if it exists on the menu. Otherwise,
        return "This item is currently unavailable!"
        fulfillOrder: if the orders array is not empty, return "The {item} is ready!". If the orders array is empty,
        return "All orders have been fulfilled!"
        listOrders: returns the list of orders taken, otherwise, an empty array.
        dueAmount: returns the total amount due for the orders taken.
        cheapestItem: returns the name of the cheapest item on the menu.
        drinksOnly: returns only the item names of type drink from the menu.
        foodOnly: returns only the item names of type food from the menu.
        IMPORTANT: Orders are fulfilled in a FIFO (first-in, first-out) order.
     */


    private final MenuItem[] menu;
    private final List<String> orders;

    public CoffeeShop(MenuItem[] menu) {
        this.menu = menu;
        this.orders = new ArrayList<>();
    }

    public String addOrder(String itemName) {
        for (MenuItem item : menu) {
            if (item.name().equalsIgnoreCase(itemName)) {
                orders.add(itemName);
                return "Order added!";
            }
        }
        return "This item is currently unavailable!";
    }

    public String fulfillOrder() {
        if (!orders.isEmpty()) {
            String fulfilledOrder = orders.removeFirst();
            return "The " + fulfilledOrder + " is ready!";
        }
        return "All orders have been fulfilled!";
    }

    public List<String> listOrders() {
        return new ArrayList<>(orders);
    }

    public double dueAmount() {
        double total = 0;
        for (String order : orders) {
            for (MenuItem item : menu) {
                if (item.name().equalsIgnoreCase(order)) {
                    total += item.price();
                }
            }
        }
        return total;
    }


    public String cheapestItem() {
        MenuItem cheapest = menu[0];
        for (MenuItem item : menu) {
            if (item.price() < cheapest.price()) {
                cheapest = item;
            }
        }
        return cheapest.name();
    }

    public List<String> drinksOnly() {
        List<String> drinks = new ArrayList<>();
        for (MenuItem item : menu) {
            if (item.type().equalsIgnoreCase("drink")) {
                drinks.add(item.name());
            }
        }
        return drinks;
    }

    public List<String> foodOnly() {
        List<String> foods = new ArrayList<>();
        for (MenuItem item : menu) {
            if (item.type().equalsIgnoreCase("food")) {
                foods.add(item.name());
            }
        }
        return foods;
    }

    public static void main(String[] args) {
        MenuItem[] menu = {
                new MenuItem("Coffee", "drink", 3.5),
                new MenuItem("Sandwich", "food", 5.0),
                new MenuItem("Tea", "drink", 2.5),
                new MenuItem("Cake", "food", 4.0)
        };

        CoffeeShop coffeeShop = new CoffeeShop(menu);

        System.out.println(coffeeShop.addOrder("Coffee")); // Order added!
        System.out.println(coffeeShop.addOrder("Burger")); // This item is currently unavailable!
        System.out.println(coffeeShop.fulfillOrder()); // The Coffee is ready!
        System.out.println(coffeeShop.fulfillOrder()); // All orders have been fulfilled!
        System.out.println("Cheapest Item: " + coffeeShop.cheapestItem()); // Tea
        System.out.println("Drinks Only: " + coffeeShop.drinksOnly()); // [Coffee, Tea]
        System.out.println("Food Only: " + coffeeShop.foodOnly()); // [Sandwich, Cake]
    }
}

/**
 * @param type "food" or "drink"
 */
record MenuItem(String name, String type, double price) {
}

















