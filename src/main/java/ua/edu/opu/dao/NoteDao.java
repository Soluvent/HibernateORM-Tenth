package ua.edu.opu.dao;

import ua.edu.opu.model.Note;
import ua.edu.opu.util.HibernateUtil;
import org.hibernate.Session;
import org.hibernate.Transaction;
import java.util.List;

/**
 * Data Access Object для роботи з нотатками.
 * Містить CRUD-операції та методи для роботи з обраними нотатками (Завдання 6).
 */
public class NoteDao {

    /**
     * Зберігає нову нотатку в базі даних.
     * @param note нотатка для збереження
     */
    public void save(Note note) {
        Transaction transaction = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            transaction = session.beginTransaction();
            session.persist(note);
            transaction.commit();
        } catch (Exception e) {
            if (transaction != null) transaction.rollback();
            e.printStackTrace();
        }
    }

    /**
     * Повертає список усіх нотаток.
     * @return список нотаток
     */
    public List<Note> getAll() {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.createQuery("from Note", Note.class).list();
        }
    }

    /**
     * Знаходить нотатку за ідентифікатором.
     * @param id ідентифікатор нотатки
     * @return нотатка або null, якщо не знайдено
     */
    public Note findById(Long id) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.get(Note.class, id);
        }
    }

    /**
     * Видаляє нотатку з бази даних.
     * @param note нотатка для видалення
     */
    public void delete(Note note) {
        Transaction transaction = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            transaction = session.beginTransaction();
            session.remove(note);
            transaction.commit();
        } catch (Exception e) {
            if (transaction != null) transaction.rollback();
            e.printStackTrace();
        }
    }

    /**
     * Оновлює існуючу нотатку в базі даних.
     * @param note нотатка для оновлення
     */
    public void update(Note note) {
        Transaction transaction = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            transaction = session.beginTransaction();
            session.merge(note);
            transaction.commit();
        } catch (Exception e) {
            if (transaction != null) transaction.rollback();
            e.printStackTrace();
        }
    }

    // ============================================================
    // Завдання 6: Методи для роботи з обраними нотатками
    // ============================================================

    /**
     * Позначає нотатку як обрану за заданим ідентифікатором.
     * Змінює значення поля favorite на true.
     * 
     * @param id ідентифікатор нотатки
     * @return true, якщо операція успішна; false, якщо нотатку не знайдено
     */
    public boolean markAsFavorite(Long id) {
        Transaction transaction = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            transaction = session.beginTransaction();
            
            Note note = session.get(Note.class, id);
            if (note == null) {
                return false;
            }
            
            note.setFavorite(true);
            session.merge(note);
            transaction.commit();
            return true;
        } catch (Exception e) {
            if (transaction != null) transaction.rollback();
            e.printStackTrace();
            return false;
        }
    }

    /**
     * Знімає позначку обраної нотатки за заданим ідентифікатором.
     * Змінює значення поля favorite на false.
     * 
     * @param id ідентифікатор нотатки
     * @return true, якщо операція успішна; false, якщо нотатку не знайдено
     */
    public boolean unmarkAsFavorite(Long id) {
        Transaction transaction = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            transaction = session.beginTransaction();
            
            Note note = session.get(Note.class, id);
            if (note == null) {
                return false;
            }
            
            note.setFavorite(false);
            session.merge(note);
            transaction.commit();
            return true;
        } catch (Exception e) {
            if (transaction != null) transaction.rollback();
            e.printStackTrace();
            return false;
        }
    }

    /**
     * Повертає список лише обраних нотаток.
     * Використовує HQL-запит для фільтрації за полем favorite.
     * 
     * @return список обраних нотаток
     */
    public List<Note> getFavorites() {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.createQuery(
                "from Note where favorite = true", 
                Note.class
            ).list();
        }
    }

    /**
     * Перемикає статус обраної нотатки на протилежний.
     * Якщо нотатка була обраною - знімає позначку, і навпаки.
     * 
     * @param id ідентифікатор нотатки
     * @return true, якщо операція успішна; false, якщо нотатку не знайдено
     */
    public boolean toggleFavorite(Long id) {
        Transaction transaction = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            transaction = session.beginTransaction();
            
            Note note = session.get(Note.class, id);
            if (note == null) {
                return false;
            }
            
            note.setFavorite(!note.isFavorite());
            session.merge(note);
            transaction.commit();
            return true;
        } catch (Exception e) {
            if (transaction != null) transaction.rollback();
            e.printStackTrace();
            return false;
        }
    }

    /**
     * Підраховує кількість обраних нотаток.
     * 
     * @return кількість обраних нотаток
     */
    public long countFavorites() {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.createQuery(
                "select count(n) from Note n where n.favorite = true", 
                Long.class
            ).getSingleResult();
        }
    }

    /**
     * Видаляє всі нотатки з бази даних.
     * Використовується для очищення під час тестування.
     */
    public void deleteAll() {
        Transaction transaction = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            transaction = session.beginTransaction();
            session.createMutationQuery("delete from Note").executeUpdate();
            transaction.commit();
        } catch (Exception e) {
            if (transaction != null) transaction.rollback();
            e.printStackTrace();
        }
    }
}
