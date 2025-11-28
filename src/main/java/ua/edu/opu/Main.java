package ua.edu.opu;

import ua.edu.opu.dao.NoteDao;
import ua.edu.opu.model.Note;
import ua.edu.opu.util.HibernateUtil;

import java.util.List;
import java.util.Scanner;

/**
 * Головний клас застосунку для управління нотатками.
 * Реалізує консольний інтерфейс з меню для роботи з нотатками.
 */
public class Main {
    
    private static final NoteDao dao = new NoteDao();
    private static final Scanner scanner = new Scanner(System.in);
    
    public static void main(String[] args) {
        System.out.println("===========================================");
        System.out.println("  СИСТЕМА УПРАВЛІННЯ НОТАТКАМИ (Hibernate)");
        System.out.println("===========================================");
        
        while (true) {
            printMenu();
            int choice = readInt("Ваш вибір: ");
            
            switch (choice) {
                case 1 -> addNote();
                case 2 -> viewAllNotes();
                case 3 -> viewFavorites();
                case 4 -> markFavorite();
                case 5 -> unmarkFavorite();
                case 6 -> deleteNote();
                case 7 -> addTestData();
                case 0 -> {
                    System.out.println("Вихід із програми.");
                    HibernateUtil.shutdown();
                    System.exit(0);
                }
                default -> System.out.println("Невірний вибір. Спробуйте ще раз.");
            }
        }
    }
    
    private static void printMenu() {
        System.out.println("\n--- ГОЛОВНЕ МЕНЮ ---");
        System.out.println("1. Додати нотатку");
        System.out.println("2. Переглянути всі нотатки");
        System.out.println("3. Переглянути обрані нотатки ★");
        System.out.println("4. Позначити як обрану");
        System.out.println("5. Зняти позначку обраної");
        System.out.println("6. Видалити нотатку");
        System.out.println("7. Додати тестові дані");
        System.out.println("0. Вихід");
    }
    
    private static void addNote() {
        System.out.print("Заголовок: ");
        String title = scanner.nextLine();
        System.out.print("Текст: ");
        String content = scanner.nextLine();
        
        Note note = new Note(title, content);
        dao.save(note);
        System.out.println("Нотатку успішно додано!");
    }
    
    private static void viewAllNotes() {
        List<Note> notes = dao.getAll();
        if (notes.isEmpty()) {
            System.out.println("Нотаток поки немає.");
            return;
        }
        
        System.out.println("\n--- Список усіх нотаток ---");
        for (Note note : notes) {
            System.out.println(note);
        }
        System.out.println("Всього: " + notes.size() + " нотаток");
        System.out.println("Обраних: " + dao.countFavorites() + " ★");
    }
    
    private static void viewFavorites() {
        List<Note> favorites = dao.getFavorites();
        if (favorites.isEmpty()) {
            System.out.println("Обраних нотаток поки немає.");
            return;
        }
        
        System.out.println("\n--- Обрані нотатки ★ ---");
        for (Note note : favorites) {
            System.out.println(note);
        }
        System.out.println("Всього обраних: " + favorites.size());
    }
    
    private static void markFavorite() {
        long id = readInt("Введіть ID нотатки для позначення як обраної: ");
        
        if (dao.markAsFavorite(id)) {
            System.out.println("Нотатку позначено як обрану ★");
        } else {
            System.out.println("Нотатку з ID " + id + " не знайдено.");
        }
    }
    
    private static void unmarkFavorite() {
        long id = readInt("Введіть ID нотатки для зняття позначки обраної: ");
        
        if (dao.unmarkAsFavorite(id)) {
            System.out.println("Позначку обраної знято.");
        } else {
            System.out.println("Нотатку з ID " + id + " не знайдено.");
        }
    }
    
    private static void deleteNote() {
        long id = readInt("Введіть ID нотатки для видалення: ");
        
        Note note = dao.findById(id);
        if (note != null) {
            dao.delete(note);
            System.out.println("Нотатку видалено.");
        } else {
            System.out.println("Нотатку з ID " + id + " не знайдено.");
        }
    }
    
    private static void addTestData() {
        System.out.println("Додавання тестових даних...");
        
        Note note1 = new Note("Список покупок", "Молоко, хліб, яйця, сир");
        Note note2 = new Note("Ідеї для проєкту", "Використати Hibernate для ORM, написати тести JUnit");
        Note note3 = new Note("Важлива зустріч", "Зустріч з командою о 14:00");
        Note note4 = new Note("Рецепт борщу", "Буряк, капуста, картопля, морква, цибуля");
        Note note5 = new Note("Навчальні цілі", "Вивчити Hibernate, Spring, Docker");
        
        dao.save(note1);
        dao.save(note2);
        dao.save(note3);
        dao.save(note4);
        dao.save(note5);
        
        // Позначаємо деякі нотатки як обрані
        dao.markAsFavorite(note2.getId());
        dao.markAsFavorite(note3.getId());
        
        System.out.println("Тестові дані успішно додано!");
        System.out.println("Додано 5 нотаток, з них 2 позначено як обрані ★");
    }
    
    private static int readInt(String prompt) {
        System.out.print(prompt);
        try {
            return Integer.parseInt(scanner.nextLine());
        } catch (NumberFormatException e) {
            return -1;
        }
    }
}
