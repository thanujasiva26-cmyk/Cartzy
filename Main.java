import java.util.Scanner;

public class Main {
    private static Scanner scanner = new Scanner(System.in);

    private static String readText(String message) {
        System.out.print(message);
        return scanner.nextLine().trim();
    }

    private static int readNumber(String message) {
        while (true) {
            try {
                return Integer.parseInt(readText(message));
            } catch (NumberFormatException exception) {
                System.out.println("Please enter a whole number.");
            }
        }
    }

    private static double readPrice(String message) {
        while (true) {
            try {
                return Double.parseDouble(readText(message));
            } catch (NumberFormatException exception) {
                System.out.println("Please enter a valid price.");
            }
        }
    }

    private static void showMenu() {
        System.out.println("\n=== CARTZY - SHOPPING CART MANAGEMENT ===");
        System.out.println("1. View products");
        System.out.println("2. Add product");
        System.out.println("3. Add product to cart");
        System.out.println("4. View cart and total");
        System.out.println("5. Update product quantity");
        System.out.println("6. Remove product from cart");
        System.out.println("0. Exit");
    }

    public static void main(String[] args) {
        CartService service = new CartService();
        int choice;

        do {
            showMenu();
            choice = readNumber("Choose an option: ");

            if (choice == 1) {
                service.listProducts();
            } else if (choice == 2) {
                String name = readText("Product name: ");
                String category = readText("Category: ");
                double price = readPrice("Price: ");
                service.addProduct(name, category, price);
            } else if (choice == 3) {
                service.listProducts();
                int productId = readNumber("Product ID: ");
                int quantity = readNumber("Quantity: ");
                service.addToCart(productId, quantity);
            } else if (choice == 4) {
                service.viewCart();
            } else if (choice == 5) {
                service.viewCart();
                int productId = readNumber("Product ID to update: ");
                int quantity = readNumber("New quantity: ");
                service.updateQuantity(productId, quantity);
            } else if (choice == 6) {
                service.viewCart();
                int productId = readNumber("Product ID to remove: ");
                service.removeFromCart(productId);
            } else if (choice == 0) {
                System.out.println("Thank you for shopping with CARTZY!");
            } else {
                System.out.println("Please choose an option from the menu.");
            }
        } while (choice != 0);

        scanner.close();
    }
}
