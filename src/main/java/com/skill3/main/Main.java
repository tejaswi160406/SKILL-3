package com.skill3.main;

import com.skill3.dao.ProductDAO;
import com.skill3.entity.Product;
import com.skill3.util.HibernateUtil;

import java.util.List;

public class Main {

    public static void main(String[] args) {

        ProductDAO dao = new ProductDAO();

        // ══════════════════════════════════════════════════════════════
        // TASK 1 & 2: Use Product entity + add 5–8 additional records
        // ══════════════════════════════════════════════════════════════
        System.out.println("\n===== TASK 1 & 2: Inserting Products =====");

        dao.addProduct(new Product("Laptop",      "Electronics",     75000.00, 10));
        dao.addProduct(new Product("Mouse",       "Electronics",      500.00,  50));
        dao.addProduct(new Product("Keyboard",    "Electronics",     1500.00,  30));
        dao.addProduct(new Product("Monitor",     "Electronics",    15000.00,  15));
        dao.addProduct(new Product("Headphones",  "Audio",           3000.00,  25));
        dao.addProduct(new Product("Webcam",      "Electronics",     2500.00,   0));
        dao.addProduct(new Product("USB Hub",     "Accessories",      800.00,  40));
        dao.addProduct(new Product("Pen Drive",   "Accessories",      400.00,  60));

        // ══════════════════════════════════════════════════════════════
        // TASK 3a: Sort by price ASCENDING
        // ══════════════════════════════════════════════════════════════
        System.out.println("\n===== TASK 3a: Products Sorted by Price ASC =====");
        dao.getProductsSortedByPriceAsc().forEach(System.out::println);

        // ══════════════════════════════════════════════════════════════
        // TASK 3b: Sort by price DESCENDING
        // ══════════════════════════════════════════════════════════════
        System.out.println("\n===== TASK 3b: Products Sorted by Price DESC =====");
        dao.getProductsSortedByPriceDesc().forEach(System.out::println);

        // ══════════════════════════════════════════════════════════════
        // TASK 4: Sort by quantity HIGHEST FIRST
        // ══════════════════════════════════════════════════════════════
        System.out.println("\n===== TASK 4: Products Sorted by Quantity DESC =====");
        dao.getProductsSortedByQuantityDesc().forEach(System.out::println);

        // ══════════════════════════════════════════════════════════════
        // TASK 5a: Pagination – first 3 products
        // ══════════════════════════════════════════════════════════════
        System.out.println("\n===== TASK 5a: First 3 Products =====");
        dao.getFirstThreeProducts().forEach(System.out::println);

        // ══════════════════════════════════════════════════════════════
        // TASK 5b: Pagination – next 3 products
        // ══════════════════════════════════════════════════════════════
        System.out.println("\n===== TASK 5b: Next 3 Products =====");
        dao.getNextThreeProducts().forEach(System.out::println);

        // ══════════════════════════════════════════════════════════════
        // TASK 6a: Count total products
        // ══════════════════════════════════════════════════════════════
        System.out.println("\n===== TASK 6a: Total Product Count =====");
        System.out.println("Total products: " + dao.countAllProducts());

        // ══════════════════════════════════════════════════════════════
        // TASK 6b: Count products where quantity > 0
        // ══════════════════════════════════════════════════════════════
        System.out.println("\n===== TASK 6b: Products with Quantity > 0 =====");
        System.out.println("In-stock products: " + dao.countProductsWithQuantityGreaterThanZero());

        // ══════════════════════════════════════════════════════════════
        // TASK 6c: Count products grouped by description
        // ══════════════════════════════════════════════════════════════
        System.out.println("\n===== TASK 6c: Count Grouped by Description =====");
        for (Object[] row : dao.countProductsGroupedByDescription()) {
            System.out.println("Description: " + row[0] + " | Count: " + row[1]);
        }

        // ══════════════════════════════════════════════════════════════
        // TASK 6d: Min and max price
        // ══════════════════════════════════════════════════════════════
        System.out.println("\n===== TASK 6d: Min and Max Price =====");
        Object[] minMax = dao.getMinMaxPrice();
        System.out.println("Min Price: " + minMax[0] + " | Max Price: " + minMax[1]);

        // ══════════════════════════════════════════════════════════════
        // TASK 7: GROUP BY description
        // ══════════════════════════════════════════════════════════════
        System.out.println("\n===== TASK 7: GROUP BY Description =====");
        for (Object[] row : dao.groupProductsByDescription()) {
            System.out.println("Description: " + row[0] + " | Count: " + row[1]);
        }

        // ══════════════════════════════════════════════════════════════
        // TASK 8: WHERE – filter by price range (500 to 5000)
        // ══════════════════════════════════════════════════════════════
        System.out.println("\n===== TASK 8: Products Between Price 500 and 5000 =====");
        dao.getProductsByPriceRange(500, 5000).forEach(System.out::println);

        // ══════════════════════════════════════════════════════════════
        // TASK 9a: LIKE – names starting with 'K'
        // ══════════════════════════════════════════════════════════════
        System.out.println("\n===== TASK 9a: Names Starting With 'K' =====");
        dao.getProductsNameStartingWith("K").forEach(System.out::println);

        // ══════════════════════════════════════════════════════════════
        // TASK 9b: LIKE – names ending with 'e'
        // ══════════════════════════════════════════════════════════════
        System.out.println("\n===== TASK 9b: Names Ending With 'e' =====");
        dao.getProductsNameEndingWith("e").forEach(System.out::println);

        // ══════════════════════════════════════════════════════════════
        // TASK 9c: LIKE – names containing 'a'
        // ══════════════════════════════════════════════════════════════
        System.out.println("\n===== TASK 9c: Names Containing 'a' =====");
        dao.getProductsNameContaining("a").forEach(System.out::println);

        // ══════════════════════════════════════════════════════════════
        // TASK 9d: LIKE – names with exact length of 5 characters
        // ══════════════════════════════════════════════════════════════
        System.out.println("\n===== TASK 9d: Names with Exactly 5 Characters =====");
        dao.getProductsNameWithExactLength(5).forEach(System.out::println);

        // ══════════════════════════════════════════════════════════════
        // TASK 10: Push to GitHub – see README.md for instructions
        // ══════════════════════════════════════════════════════════════

        HibernateUtil.shutdown();
        System.out.println("\n===== All Tasks Completed Successfully =====");
    }
}
