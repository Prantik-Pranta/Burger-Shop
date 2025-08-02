import java.util.ArrayList;
import java.util.Scanner;

// Main class for the Burger Ordering System
public class BurgerShop {
    private ArrayList<Burger> orders;
    private Scanner scanner;

    public BurgerShop() {
        this.orders = new ArrayList<>();
        this.scanner = new Scanner(System.in);
    }

    public void addOrder() {
        try {
            System.out.print("Enter burger type (e.g., Beef, Chicken): ");
            String type = scanner.nextLine();
            System.out.print("Enter base price: ");
            double price = scanner.nextDouble();
            scanner.nextLine(); // Consume newline

            Burger burger = new Burger(type, price);
            orders.add(burger);
            System.out.println("Regular burger added successfully!");
        } catch (BurgerOrderException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    public void addDeluxeOrder() {
        try {
            System.out.print("Enter burger type (e.g., Beef, Chicken): ");
            String type = scanner.nextLine();
            System.out.print("Enter base price: ");
            double price = scanner.nextDouble();
            scanner.nextLine(); // Consume newline

            DeluxeBurger deluxeBurger = new DeluxeBurger(type, price);
            System.out.print("Add extra toppings: ");
            String toppings = scanner.nextLine();
            deluxeBurger.addExtraToppings(toppings);
            System.out.print("Include drink? (true/false): ");
            boolean withDrink = scanner.nextBoolean();
            deluxeBurger.includeDrink(withDrink);
            orders.add(deluxeBurger);
            System.out.println("Deluxe burger added successfully!");
        } catch (BurgerOrderException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    public void removeOrder() {
        System.out.print("Enter order number to remove (0 to " + (orders.size() - 1) + "): ");
        int index = scanner.nextInt();
        scanner.nextLine(); // Consume newline
        if (index >= 0 && index < orders.size()) {
            orders.remove(index);
            System.out.println("Order removed successfully.");
        } else {
            System.out.println("Invalid order number.");
        }
    }

    public void displayOrders() {
        if (orders.isEmpty()) {
            System.out.println("No orders to display.");
        } else {
            for (int i = 0; i < orders.size(); i++) {
                System.out.println("\nOrder #" + (i + 1));
                orders.get(i).displayDetails();
                double discountedPrice = orders.get(i).applyDiscount(orders.get(i).getPrice());
                System.out.println("Price after discount: $" + String.format("%.2f", discountedPrice));
            }
        }
    }

    public void start() {
        boolean running = true;
        while (running) {
            System.out.println("\n=== Burger Ordering System ===");
            System.out.println("1. Add Regular Burger");
            System.out.println("2. Add Deluxe Burger");
            System.out.println("3. Remove Order");
            System.out.println("4. Display Orders");
            System.out.println("5. Exit");
            System.out.print("Choose an option: ");

            int choice = scanner.nextInt();
            scanner.nextLine(); // Consume newline
            switch (choice) {
                case 1:
                    addOrder();
                    break;
                case 2:
                    addDeluxeOrder();
                    break;
                case 3:
                    removeOrder();
                    break;
                case 4:
                    displayOrders();
                    break;
                case 5:
                    running = false;
                    System.out.println("Thank you for using the Burger Ordering System!");
                    break;
                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        }
        scanner.close();
    }

  //main
    public static void main(String[] args) {
        BurgerShop burgerShop = new BurgerShop();
        burgerShop.start();
    }
}