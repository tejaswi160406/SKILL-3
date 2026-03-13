package com.skill3.dao;

import com.skill3.entity.Product;
import com.skill3.util.HibernateUtil;
import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.query.Query;

import java.util.List;

public class ProductDAO {

    // ─── Task 1 & 2: Use Product entity and add 5-8 additional records ───────────

    public void addProduct(Product product) {
        Transaction tx = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            tx = session.beginTransaction();
            session.persist(product);
            tx.commit();
            System.out.println("Product saved: " + product);
        } catch (Exception e) {
            if (tx != null) tx.rollback();
            e.printStackTrace();
        }
    }

    // ─── Task 3a: Sort all products by price ASCENDING ───────────────────────────

    public List<Product> getProductsSortedByPriceAsc() {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Query<Product> query = session.createQuery(
                    "FROM Product p ORDER BY p.price ASC", Product.class);
            return query.getResultList();
        }
    }

    // ─── Task 3b: Sort all products by price DESCENDING ──────────────────────────

    public List<Product> getProductsSortedByPriceDesc() {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Query<Product> query = session.createQuery(
                    "FROM Product p ORDER BY p.price DESC", Product.class);
            return query.getResultList();
        }
    }

    // ─── Task 4: Sort products by quantity HIGHEST FIRST ─────────────────────────

    public List<Product> getProductsSortedByQuantityDesc() {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Query<Product> query = session.createQuery(
                    "FROM Product p ORDER BY p.quantity DESC", Product.class);
            return query.getResultList();
        }
    }

    // ─── Task 5a: Pagination – first 3 products ───────────────────────────────────

    public List<Product> getFirstThreeProducts() {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Query<Product> query = session.createQuery(
                    "FROM Product p ORDER BY p.id ASC", Product.class);
            query.setFirstResult(0);   // offset
            query.setMaxResults(3);    // limit
            return query.getResultList();
        }
    }

    // ─── Task 5b: Pagination – next 3 products ────────────────────────────────────

    public List<Product> getNextThreeProducts() {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Query<Product> query = session.createQuery(
                    "FROM Product p ORDER BY p.id ASC", Product.class);
            query.setFirstResult(3);   // skip first 3
            query.setMaxResults(3);    // next 3
            return query.getResultList();
        }
    }

    // ─── Task 6a: Count total number of products ──────────────────────────────────

    public long countAllProducts() {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Query<Long> query = session.createQuery(
                    "SELECT COUNT(p) FROM Product p", Long.class);
            return query.getSingleResult();
        }
    }

    // ─── Task 6b: Count products where quantity > 0 ───────────────────────────────

    public long countProductsWithQuantityGreaterThanZero() {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Query<Long> query = session.createQuery(
                    "SELECT COUNT(p) FROM Product p WHERE p.quantity > 0", Long.class);
            return query.getSingleResult();
        }
    }

    // ─── Task 6c: Count products grouped by description ──────────────────────────

    public List<Object[]> countProductsGroupedByDescription() {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Query<Object[]> query = session.createQuery(
                    "SELECT p.description, COUNT(p) FROM Product p GROUP BY p.description",
                    Object[].class);
            return query.getResultList();
        }
    }

    // ─── Task 6d: Find minimum and maximum price ──────────────────────────────────

    public Object[] getMinMaxPrice() {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Query<Object[]> query = session.createQuery(
                    "SELECT MIN(p.price), MAX(p.price) FROM Product p", Object[].class);
            return query.getSingleResult();
        }
    }

    // ─── Task 7: GROUP BY description ────────────────────────────────────────────

    public List<Object[]> groupProductsByDescription() {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Query<Object[]> query = session.createQuery(
                    "SELECT p.description, COUNT(p) FROM Product p GROUP BY p.description ORDER BY COUNT(p) DESC",
                    Object[].class);
            return query.getResultList();
        }
    }

    // ─── Task 8: WHERE clause – filter by price range ────────────────────────────

    public List<Product> getProductsByPriceRange(double minPrice, double maxPrice) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Query<Product> query = session.createQuery(
                    "FROM Product p WHERE p.price BETWEEN :minPrice AND :maxPrice ORDER BY p.price ASC",
                    Product.class);
            query.setParameter("minPrice", minPrice);
            query.setParameter("maxPrice", maxPrice);
            return query.getResultList();
        }
    }

    // ─── Task 9a: LIKE – names STARTING WITH certain letters ─────────────────────

    public List<Product> getProductsNameStartingWith(String prefix) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Query<Product> query = session.createQuery(
                    "FROM Product p WHERE p.name LIKE :pattern", Product.class);
            query.setParameter("pattern", prefix + "%");
            return query.getResultList();
        }
    }

    // ─── Task 9b: LIKE – names ENDING WITH certain letters ───────────────────────

    public List<Product> getProductsNameEndingWith(String suffix) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Query<Product> query = session.createQuery(
                    "FROM Product p WHERE p.name LIKE :pattern", Product.class);
            query.setParameter("pattern", "%" + suffix);
            return query.getResultList();
        }
    }

    // ─── Task 9c: LIKE – names CONTAINING a substring ────────────────────────────

    public List<Product> getProductsNameContaining(String substring) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Query<Product> query = session.createQuery(
                    "FROM Product p WHERE p.name LIKE :pattern", Product.class);
            query.setParameter("pattern", "%" + substring + "%");
            return query.getResultList();
        }
    }

    // ─── Task 9d: LIKE – names with an EXACT CHARACTER LENGTH ────────────────────

    public List<Product> getProductsNameWithExactLength(int length) {
        // Build a string of underscores equal to the desired length
        String pattern = "_".repeat(length);
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Query<Product> query = session.createQuery(
                    "FROM Product p WHERE p.name LIKE :pattern", Product.class);
            query.setParameter("pattern", pattern);
            return query.getResultList();
        }
    }
}
