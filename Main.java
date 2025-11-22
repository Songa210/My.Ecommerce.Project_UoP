import com.ecommerce.Product;
import com.ecommerce.Customer;
import com.ecommerce.orders.Order;

public class Main {
    public static void main(String[] args) {
        // create products
        Product p1 = new Product("P001","T-shirt", 19.99);
        Product p2 = new Product("P002","Mug", 8.50);
        Product p3 = new Product("P003","Notebook", 4.25);

        // customer
        Customer c = new Customer("C100","Alice");

        // browse & add to cart
        System.out.println("Available products:");
        System.out.println(p1);
        System.out.println(p2);
        System.out.println(p3);

        c.addToCart(p1);
        c.addToCart(p2);
        System.out.println("\nCustomer after adding items:");
        System.out.println(c);

        // place order
        try {
            Order order = c.placeOrder("O5001");
            System.out.println("\nOrder placed:");
            System.out.println(order.summary());

            // update status example
            order.setStatus(Order.Status.PROCESSING);
            System.out.println("After updating status: " + order.getStatus());
        } catch (IllegalStateException e) {
            System.err.println("Error placing order: " + e.getMessage());
        }

        // try to place empty order to show error handling
        try {
            c.placeOrder("O5002");
        } catch (IllegalStateException e) {
            System.err.println("Expected error (empty cart): " + e.getMessage());
        }
    }
}
