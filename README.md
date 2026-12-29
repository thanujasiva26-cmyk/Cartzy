# CARTZY - Shopping Cart Management System
A beginner-friendly Core Java console application to manage products and a shopping cart.

## Features
- View available products
- Add products
- Add products to the cart
- View cart items and total price
- Update product quantities
- Remove products from the cart
- Save and load data using Java object serialization

## Run
Open a terminal in this folder and run:
```text
javac *.java
java Main
```
The application creates `cart-data.dat` automatically to store products and cart items.

## Files
1. `Product.java` - stores product details.
2. `CartItem.java` - stores a product ID and quantity.
3. `DataFile.java` - groups products and cart items.
4. `FileHandler.java` - loads and saves application data.
5. `CartService.java` - contains shopping cart operations.
6. `Main.java` - displays the menu and starts the program.

