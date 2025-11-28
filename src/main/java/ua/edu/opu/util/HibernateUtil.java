package ua.edu.opu.util;

import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

/**
 * Утилітний клас для ініціалізації та управління SessionFactory.
 * Використовує патерн Singleton для забезпечення єдиного екземпляра фабрики сесій.
 */
public class HibernateUtil {
    private static final SessionFactory sessionFactory = buildSessionFactory();

    private static SessionFactory buildSessionFactory() {
        try {
            return new Configuration().configure().buildSessionFactory();
        } catch (Throwable ex) {
            System.err.println("Помилка створення SessionFactory: " + ex);
            throw new ExceptionInInitializerError(ex);
        }
    }

    /**
     * Повертає єдиний екземпляр SessionFactory.
     * @return SessionFactory для створення сесій Hibernate
     */
    public static SessionFactory getSessionFactory() {
        return sessionFactory;
    }

    /**
     * Закриває SessionFactory та звільняє всі ресурси.
     */
    public static void shutdown() {
        getSessionFactory().close();
    }
}
