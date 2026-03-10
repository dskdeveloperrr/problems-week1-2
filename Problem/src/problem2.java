import java.util.*;

public class problem2 {

    // productId -> stock count
    static HashMap<String, Integer> stock = new HashMap<>();

    // productId -> waiting list (FIFO)
    static HashMap<String, LinkedList<Integer>> waitingList = new HashMap<>();

    // Add product to inventory
    public static void addProduct(String productId, int quantity) {
        stock.put(productId, quantity);
        waitingList.put(productId, new LinkedList<>());
    }

    // Check stock
    public static void checkStock(String productId) {

        int quantity = stock.getOrDefault(productId, 0);

        System.out.println("checkStock(" + productId + ") → " + quantity + " units available");
    }

    // Purchase item (thread-safe)
    public synchronized static void purchaseItem(String productId, int userId) {

        int quantity = stock.getOrDefault(productId, 0);

        if (quantity > 0) {

            stock.put(productId, quantity - 1);

            System.out.println(
                    "purchaseItem(" + productId + ", userId=" + userId +
                            ") → Success, " + (quantity - 1) + " units remaining");

        } else {

            LinkedList<Integer> queue = waitingList.get(productId);
            queue.add(userId);

            System.out.println(
                    "purchaseItem(" + productId + ", userId=" + userId +
                            ") → Added to waiting list, position #" + queue.size());
        }
    }

    public static void main(String[] args) {

        String product = "IPHONE15_256GB";

        // Initial stock
        addProduct(product, 5);

        checkStock(product);

        // Simulate purchases
        purchaseItem(product, 12345);
        purchaseItem(product, 67890);
        purchaseItem(product, 11111);
        purchaseItem(product, 22222);
        purchaseItem(product, 33333);

        // Stock finished → waiting list
        purchaseItem(product, 44444);
        purchaseItem(product, 55555);
    }
}