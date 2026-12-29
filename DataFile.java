import java.io.Serializable;
import java.util.ArrayList;

public class DataFile implements Serializable {
    private static final long serialVersionUID = 1L;

    private ArrayList<Product> products = new ArrayList<>();
    private ArrayList<CartItem> cartItems = new ArrayList<>();

    public ArrayList<Product> getProducts() {
        return products;
    }

    public ArrayList<CartItem> getCartItems() {
        return cartItems;
    }
}
