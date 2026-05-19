package hr.algebra.vjezba;
import hr.algebra.vjezba.modul.Product;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;
import java.math.BigDecimal;

public class Main {

    private static final SessionFactory factory = new Configuration()
                    .configure("hibernate.cfg.xml")
                    .buildSessionFactory();

    public static void main(String[] args) {
        addProduct();
        updateProduct(1L);
        deleteProduct(1L);
        factory.close();
    }

    public static void addProduct() {

        Session session = factory.openSession();
        Transaction tx = null;

        try {
            tx = session.beginTransaction();
            Product p =
                    new Product("Laptop",
                            new BigDecimal("1500"));
            session.persist(p);
            tx.commit();

            System.out.println("Product added!");
        } catch (Exception e) {
            if (tx != null) {
                tx.rollback();
            }
            e.printStackTrace();
        } finally {
            session.close();
        }
    }

    public static void updateProduct(Long id) {

        Session session = factory.openSession();
        Transaction tx = null;

        try {
            tx = session.beginTransaction();
            Product p = session.get(Product.class, id);
            if (p != null) {
                p.setName("Gaming Laptop");
                p.setPrice(new BigDecimal("2200"));
                session.merge(p);
                System.out.println("Product updated!");
            }
            tx.commit();
        } catch (Exception e) {
            if (tx != null) {
                tx.rollback();
            }
            e.printStackTrace();
        } finally {
            session.close();
        }
    }

    public static void deleteProduct(Long id) {

        Session session = factory.openSession();
        Transaction tx = null;

        try {
            tx = session.beginTransaction();
            Product p = session.get(Product.class, id);
            if (p != null) {
                session.remove(p);
                System.out.println("Product deleted!");
            }
            tx.commit();
        } catch (Exception e) {
            if (tx != null) {
                tx.rollback();
            }
            e.printStackTrace();
        } finally {
            session.close();
        }
    }
}