package algorithms_datastructures;

import java.util.Arrays;

/**
 * Demonstrates linear and binary search algorithms on an array of {@link Product}.
 *
 * <p>Both methods return the index of the product with the given {@code productId}
 * or {@code -1} if not found.
 */
public class SearchDemo {
    /** Linear search scans each element until a match is found. */
    public static int linearSearch(Product[] products, int targetId) {
        for (int i = 0; i < products.length; i++) {
            if (products[i].getProductId() == targetId) {
                return i;
            }
        }
        return -1;
    }

    /** Binary search works on a sorted array (by productId). */
    public static int binarySearch(Product[] sortedProducts, int targetId) {
        int left = 0;
        int right = sortedProducts.length - 1;
        while (left <= right) {
            int mid = left + (right - left) / 2;
            int midId = sortedProducts[mid].getProductId();
            if (midId == targetId) {
                return mid;
            } else if (midId < targetId) {
                left = mid + 1;
            } else {
                right = mid - 1;
            }
        }
        return -1;
    }

    /** Helper to create a sample product array. */
    private static Product[] sampleProducts() {
        return new Product[]{
                new Product(101, "Laptop", "Electronics"),
                new Product(205, "Coffee Mug", "Kitchen"),
                new Product(312, "Running Shoes", "Sports"),
                new Product(424, "Bluetooth Speaker", "Audio"),
                new Product(587, "Desk Lamp", "Furniture")
        };
    }

    public static void main(String[] args) {
        Product[] products = sampleProducts();
        // Linear search demonstration
        int idxLinear = linearSearch(products, 312);
        System.out.println("Linear search index: " + idxLinear + " -> " + (idxLinear >= 0 ? products[idxLinear] : "not found"));

        // Binary search requires a sorted array (by productId)
        Product[] sorted = Arrays.copyOf(products, products.length);
        Arrays.sort(sorted, (a, b) -> Integer.compare(a.getProductId(), b.getProductId()));
        int idxBinary = binarySearch(sorted, 312);
        System.out.println("Binary search index: " + idxBinary + " -> " + (idxBinary >= 0 ? sorted[idxBinary] : "not found"));
    }
}
