
package com.inventory.demo;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.query.Query;

import com.inventory.entity.Product;
import com.inventory.loader.ProductDataLoader;
import com.inventory.util.HibernateUtil;

public class HQLDemo {

    public static void main(String[] args) {

        SessionFactory factory = HibernateUtil.getSessionFactory();
        Session session = factory.openSession();

        try {

            // INSERT SAMPLE PRODUCTS
            ProductDataLoader.loadSampleProducts(session);

            sortProductsByPriceAscending(session);
            sortProductsByPriceDescending(session);
            sortProductsByQuantityDescending(session);

            getFirstThreeProducts(session);
            getNextThreeProducts(session);

            countTotalProducts(session);
            countProductsInStock(session);

            findMinMaxPrice(session);

            filterProductsByPriceRange(session, 20.0, 100.0);

            findProductsStartingWith(session, "D");
            findProductsContaining(session, "Desk");

        } finally {
            session.close();
            factory.close();
        }
    }

    // SORT BY PRICE ASC
    public static void sortProductsByPriceAscending(Session session) {

        Query<Product> query =
                session.createQuery("FROM Product ORDER BY price ASC", Product.class);

        List<Product> list = query.list();

        System.out.println("\nProducts sorted by price ASC");

        list.forEach(System.out::println);
    }

    // SORT BY PRICE DESC
    public static void sortProductsByPriceDescending(Session session) {

        Query<Product> query =
                session.createQuery("FROM Product ORDER BY price DESC", Product.class);

        List<Product> list = query.list();

        System.out.println("\nProducts sorted by price DESC");

        list.forEach(System.out::println);
    }

    // SORT BY QUANTITY
    public static void sortProductsByQuantityDescending(Session session) {

        Query<Product> query =
                session.createQuery("FROM Product ORDER BY quantity DESC", Product.class);

        List<Product> list = query.list();

        System.out.println("\nProducts sorted by quantity");

        for (Product p : list) {
            System.out.println(p.getName() + " - Quantity: " + p.getQuantity());
        }
    }

    // PAGINATION FIRST 3
    public static void getFirstThreeProducts(Session session) {

        Query<Product> query =
                session.createQuery("FROM Product", Product.class);

        query.setFirstResult(0);
        query.setMaxResults(3);

        List<Product> list = query.list();

        System.out.println("\nFirst 3 Products");

        list.forEach(System.out::println);
    }

    // NEXT 3 PRODUCTS
    public static void getNextThreeProducts(Session session) {

        Query<Product> query =
                session.createQuery("FROM Product", Product.class);

        query.setFirstResult(3);
        query.setMaxResults(3);

        List<Product> list = query.list();

        System.out.println("\nNext 3 Products");

        list.forEach(System.out::println);
    }

    // COUNT TOTAL PRODUCTS
    public static void countTotalProducts(Session session) {

        Query<Long> query =
                session.createQuery("SELECT COUNT(p) FROM Product p", Long.class);

        Long count = query.uniqueResult();

        System.out.println("\nTotal Products: " + count);
    }

    // COUNT PRODUCTS IN STOCK
    public static void countProductsInStock(Session session) {

        Query<Long> query =
                session.createQuery("SELECT COUNT(p) FROM Product p WHERE quantity > 0", Long.class);

        Long count = query.uniqueResult();

        System.out.println("\nProducts in Stock: " + count);
    }

    // MIN MAX PRICE
    public static void findMinMaxPrice(Session session) {

        Query<Object[]> query =
                session.createQuery("SELECT MIN(price), MAX(price) FROM Product", Object[].class);

        Object[] result = query.uniqueResult();

        System.out.println("\nMinimum Price: " + result[0]);
        System.out.println("Maximum Price: " + result[1]);
    }

    // FILTER BY PRICE RANGE
    public static void filterProductsByPriceRange(Session session, double min, double max) {

        Query<Product> query =
                session.createQuery("FROM Product WHERE price BETWEEN :min AND :max", Product.class);

        query.setParameter("min", min);
        query.setParameter("max", max);

        List<Product> list = query.list();

        System.out.println("\nProducts between " + min + " and " + max);

        for (Product p : list) {
            System.out.println(p.getName() + " - $" + p.getPrice());
        }
    }

    // LIKE STARTING
    public static void findProductsStartingWith(Session session, String prefix) {

        Query<Product> query =
                session.createQuery("FROM Product WHERE name LIKE :pattern", Product.class);

        query.setParameter("pattern", prefix + "%");

        List<Product> list = query.list();

        System.out.println("\nProducts starting with " + prefix);

        list.forEach(p -> System.out.println(p.getName()));
    }

    // LIKE CONTAIN
    public static void findProductsContaining(Session session, String text) {

        Query<Product> query =
                session.createQuery("FROM Product WHERE name LIKE :pattern", Product.class);

        query.setParameter("pattern", "%" + text + "%");

        List<Product> list = query.list();

        System.out.println("\nProducts containing " + text);

        list.forEach(p -> System.out.println(p.getName()));
    }
}

