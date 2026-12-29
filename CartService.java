import java.util.ArrayList;

public class CartService {
    private DataFile data;
    private int nextProductId;

    public CartService() {
        data = FileHandler.loadData();
        nextProductId = getNextProductId();
    }

    private int getNextProductId() {
        int largestId = 0;
        for (Product product : data.getProducts()) {
            if (product.getId() > largestId) largestId = product.getId();
        }
        return largestId + 1;
    }

    private Product findProduct(int id) {
        for (Product product : data.getProducts()) {
            if (product.getId() == id) return product;
        }
        return null;
    }

    private CartItem findCartItem(int productId) {
        for (CartItem item : data.getCartItems()) {
            if (item.getProductId() == productId) return item;
        }
        return null;
    }

    private void save() {
        FileHandler.saveData(data);
    }

    public void listProducts() {
        if (data.getProducts().isEmpty()) {
            System.out.println("No products found. Add products first.");
            return;
        }

        System.out.println("\nID | Product | Category | Price");
        for (Product product : data.getProducts()) System.out.println(product);
    }

    public void addProduct(String name, String category, double price) {
        if (name.isEmpty() || category.isEmpty() || price <= 0) {
            System.out.println("Enter valid product details and a price greater than zero.");
            return;
        }

        data.getProducts().add(new Product(nextProductId++, name, category, price));
        save();
        System.out.println("Product added successfully.");
    }

    public void addToCart(int productId, int quantity) {
        Product product = findProduct(productId);
        if (product == null) {
            System.out.println("Product not found.");
            return;
        }
        if (quantity <= 0) {
            System.out.println("Quantity must be at least 1.");
            return;
        }

        CartItem item = findCartItem(productId);
        if (item == null) {
            data.getCartItems().add(new CartItem(productId, quantity));
        } else {
            item.setQuantity(item.getQuantity() + quantity);
        }

        save();
        System.out.println("Product added to cart.");
    }

    public void viewCart() {
        if (data.getCartItems().isEmpty()) {
            System.out.println("Your cart is empty.");
            return;
        }

        double total = 0;
        System.out.println("\nID | Product | Price | Quantity | Subtotal");
        for (CartItem item : data.getCartItems()) {
            Product product = findProduct(item.getProductId());
            if (product != null) {
                double subtotal = product.getPrice() * item.getQuantity();
                total += subtotal;
                System.out.println(product.getId() + " | " + product.getName()
                        + " | Rs. " + String.format("%.2f", product.getPrice())
                        + " | " + item.getQuantity() + " | Rs. "
                        + String.format("%.2f", subtotal));
            }
        }
        System.out.println("Total: Rs. " + String.format("%.2f", total));
    }

    public void updateQuantity(int productId, int quantity) {
        CartItem item = findCartItem(productId);
        if (item == null) {
            System.out.println("Product is not in your cart.");
            return;
        }
        if (quantity <= 0) {
            System.out.println("Quantity must be at least 1.");
            return;
        }

        item.setQuantity(quantity);
        save();
        System.out.println("Quantity updated successfully.");
    }

    public void removeFromCart(int productId) {
        CartItem item = findCartItem(productId);
        if (item == null) {
            System.out.println("Product is not in your cart.");
            return;
        }

        data.getCartItems().remove(item);
        save();
        System.out.println("Product removed from cart.");
    }
}
