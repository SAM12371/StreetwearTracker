import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    private static ArrayList<Item> collection = new ArrayList<>();
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        boolean running = true;
        System.out.println("Welcome to the Streetwear & Sneaker Tracker!");

        while (running) {
            System.out.println("\n--- Main Menu ---");
            System.out.println("1. Add a new item");
            System.out.println("2. View collection");
            System.out.println("3. View total collection value");
            System.out.println("4. Exit");
            System.out.print("Choose an option: ");

            int choice = scanner.nextInt();
            scanner.nextLine(); // Consume the newline

            switch (choice) {
                case 1:
                    addItem();
                    break;
                case 2:
                    viewCollection();
                    break;
                case 3:
                    viewTotalValue();
                    break;
                case 4:
                    running = false;
                    System.out.println("Exiting tracker. Stay fresh!");
                    break;
                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        }
        scanner.close();
    }

    private static void addItem() {
        System.out.print("Enter brand (e.g., Nike, Supreme): ");
        String brand = scanner.nextLine();
        
        System.out.print("Enter item name (e.g., Jordan 1 Chicago): ");
        String name = scanner.nextLine();
        
        System.out.print("Enter category (Sneaker/Hoodie/Tee): ");
        String category = scanner.nextLine();
        
        System.out.print("Enter price: $");
        double price = scanner.nextDouble();
        scanner.nextLine(); // Consume the newline

        Item newItem = new Item(name, brand, category, price);
        collection.add(newItem);
        System.out.println("Item added successfully!");
    }

    private static void viewCollection() {
        if (collection.isEmpty()) {
            System.out.println("Your collection is currently empty.");
            return;
        }
        System.out.println("\n--- Your Collection ---");
        for (int i = 0; i < collection.size(); i++) {
            System.out.println((i + 1) + ". " + collection.get(i).toString());
        }
    }

    private static void viewTotalValue() {
        double total = 0;
        for (Item item : collection) {
            total += item.getPrice();
        }
        System.out.printf("Total Collection Value: $%.2f\n", total);
    }
}
