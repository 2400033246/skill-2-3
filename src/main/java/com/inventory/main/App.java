
package com.inventory.main;

import com.inventory.dao.ProductDAO;
import com.inventory.entity.Product;

public class App {

    public static void main(String[] args) {

        ProductDAO dao = new ProductDAO();

        // Correct constructor order:
        // (name, price, quantity, description)

        Product p1 = new Product("Laptop", 75000.0, 10, "Gaming Laptop");
        Product p2 = new Product("Mouse", 1200.0, 50, "Wireless Mouse");

        dao.saveProduct(p1);
        dao.saveProduct(p2);

        dao.updateProduct(1, 72000, 8);

        dao.deleteProduct(2);

        System.out.println("CRUD operations completed");
    }
}

