package ua.edu.opu;

import ua.edu.opu.dao.NoteDao;
import ua.edu.opu.model.Note;
import org.junit.jupiter.api.*;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Модульні тести для перевірки функціональності обраних нотаток (Завдання 6).
 * Тести використовують фреймворк JUnit 5.
 */
@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
public class FavoriteNotesTest {

    private static NoteDao dao;

    @BeforeAll
    static void setUpClass() {
        dao = new NoteDao();
    }

    @BeforeEach
    void setUp() {
        // Очищаємо базу даних перед кожним тестом
        dao.deleteAll();
    }

    @AfterAll
    static void tearDownClass() {
        // Очищаємо базу даних після всіх тестів
        dao.deleteAll();
    }

    // ============================================================
    // Тест 1: Перевірка правильності встановлення прапорця favorite
    // ============================================================
    
    @Test
    @Order(1)
    @DisplayName("Тест 1: Перевірка встановлення прапорця favorite на true")
    void testMarkAsFavorite_SetsFlag() {
        // Arrange: створюємо нову нотатку
        Note note = new Note("Тестова нотатка", "Вміст нотатки");
        dao.save(note);
        Long noteId = note.getId();
        
        // Перевіряємо, що за замовчуванням нотатка не є обраною
        Note savedNote = dao.findById(noteId);
        assertFalse(savedNote.isFavorite(), 
            "Нова нотатка не повинна бути обраною за замовчуванням");
        
        // Act: позначаємо нотатку як обрану
        boolean result = dao.markAsFavorite(noteId);
        
        // Assert: перевіряємо результат
        assertTrue(result, "Метод markAsFavorite повинен повернути true");
        
        Note updatedNote = dao.findById(noteId);
        assertTrue(updatedNote.isFavorite(), 
            "Після виклику markAsFavorite нотатка повинна бути обраною");
    }

    // ============================================================
    // Тест 2: Перевірка відсутності дублювання при повторному виклику
    // ============================================================
    
    @Test
    @Order(2)
    @DisplayName("Тест 2: Перевірка відсутності дублювання при повторному позначенні")
    void testMarkAsFavorite_NoDuplication() {
        // Arrange: створюємо і позначаємо нотатку як обрану
        Note note = new Note("Нотатка для повторного позначення", "Текст");
        dao.save(note);
        Long noteId = note.getId();
        
        // Act: позначаємо двічі
        dao.markAsFavorite(noteId);
        boolean secondResult = dao.markAsFavorite(noteId);
        
        // Assert: перевіряємо, що повторний виклик не створює проблем
        assertTrue(secondResult, 
            "Повторний виклик markAsFavorite повинен повернути true");
        
        // Перевіряємо, що нотатка все ще обрана і є лише один екземпляр
        Note updatedNote = dao.findById(noteId);
        assertTrue(updatedNote.isFavorite(), 
            "Нотатка повинна залишатися обраною після повторного виклику");
        
        // Перевіряємо, що кількість обраних нотаток = 1 (без дублювання)
        List<Note> favorites = dao.getFavorites();
        assertEquals(1, favorites.size(), 
            "Повинна бути лише одна обрана нотатка без дублювання");
    }

    // ============================================================
    // Тест 3: Перевірка коректності вибірки лише обраних записів
    // ============================================================
    
    @Test
    @Order(3)
    @DisplayName("Тест 3: Перевірка коректності вибірки лише обраних нотаток")
    void testGetFavorites_ReturnsOnlyFavorites() {
        // Arrange: створюємо кілька нотаток
        Note note1 = new Note("Звичайна нотатка 1", "Текст 1");
        Note note2 = new Note("Обрана нотатка 1", "Текст 2");
        Note note3 = new Note("Звичайна нотатка 2", "Текст 3");
        Note note4 = new Note("Обрана нотатка 2", "Текст 4");
        Note note5 = new Note("Звичайна нотатка 3", "Текст 5");
        
        dao.save(note1);
        dao.save(note2);
        dao.save(note3);
        dao.save(note4);
        dao.save(note5);
        
        // Позначаємо лише деякі нотатки як обрані
        dao.markAsFavorite(note2.getId());
        dao.markAsFavorite(note4.getId());
        
        // Act: отримуємо список обраних нотаток
        List<Note> favorites = dao.getFavorites();
        
        // Assert: перевіряємо результати
        assertEquals(2, favorites.size(), 
            "Повинно бути рівно 2 обрані нотатки");
        
        // Перевіряємо, що всі повернені нотатки дійсно обрані
        for (Note favorite : favorites) {
            assertTrue(favorite.isFavorite(), 
                "Кожна нотатка у списку обраних повинна мати прапорець favorite=true");
        }
        
        // Перевіряємо, що це саме ті нотатки, які ми позначили
        assertTrue(favorites.stream().anyMatch(n -> n.getId().equals(note2.getId())),
            "Список обраних повинен містити note2");
        assertTrue(favorites.stream().anyMatch(n -> n.getId().equals(note4.getId())),
            "Список обраних повинен містити note4");
        
        // Перевіряємо, що звичайні нотатки не потрапили у список
        assertFalse(favorites.stream().anyMatch(n -> n.getId().equals(note1.getId())),
            "Список обраних не повинен містити note1");
        assertFalse(favorites.stream().anyMatch(n -> n.getId().equals(note3.getId())),
            "Список обраних не повинен містити note3");
        assertFalse(favorites.stream().anyMatch(n -> n.getId().equals(note5.getId())),
            "Список обраних не повинен містити note5");
    }

    // ============================================================
    // Додаткові тести для повного покриття функціональності
    // ============================================================

    @Test
    @Order(4)
    @DisplayName("Тест 4: Перевірка зняття позначки обраної")
    void testUnmarkAsFavorite() {
        // Arrange: створюємо і позначаємо нотатку як обрану
        Note note = new Note("Нотатка для зняття позначки", "Текст");
        dao.save(note);
        dao.markAsFavorite(note.getId());
        
        // Перевіряємо, що нотатка обрана
        assertTrue(dao.findById(note.getId()).isFavorite());
        
        // Act: знімаємо позначку
        boolean result = dao.unmarkAsFavorite(note.getId());
        
        // Assert
        assertTrue(result, "Метод unmarkAsFavorite повинен повернути true");
        assertFalse(dao.findById(note.getId()).isFavorite(), 
            "Після зняття позначки нотатка не повинна бути обраною");
    }

    @Test
    @Order(5)
    @DisplayName("Тест 5: Перевірка markAsFavorite для неіснуючої нотатки")
    void testMarkAsFavorite_NonExistentNote() {
        // Act: намагаємося позначити неіснуючу нотатку
        boolean result = dao.markAsFavorite(999999L);
        
        // Assert
        assertFalse(result, 
            "Метод повинен повернути false для неіснуючої нотатки");
    }

    @Test
    @Order(6)
    @DisplayName("Тест 6: Перевірка підрахунку кількості обраних")
    void testCountFavorites() {
        // Arrange: створюємо нотатки
        Note note1 = new Note("Нотатка 1", "Текст");
        Note note2 = new Note("Нотатка 2", "Текст");
        Note note3 = new Note("Нотатка 3", "Текст");
        
        dao.save(note1);
        dao.save(note2);
        dao.save(note3);
        
        // Assert: спочатку обраних немає
        assertEquals(0, dao.countFavorites());
        
        // Позначаємо дві нотатки
        dao.markAsFavorite(note1.getId());
        dao.markAsFavorite(note3.getId());
        
        // Assert: тепер обраних 2
        assertEquals(2, dao.countFavorites());
    }

    @Test
    @Order(7)
    @DisplayName("Тест 7: Перевірка toggleFavorite")
    void testToggleFavorite() {
        // Arrange
        Note note = new Note("Нотатка для перемикання", "Текст");
        dao.save(note);
        Long id = note.getId();
        
        // Assert: спочатку не обрана
        assertFalse(dao.findById(id).isFavorite());
        
        // Act & Assert: перемикаємо на обрану
        dao.toggleFavorite(id);
        assertTrue(dao.findById(id).isFavorite());
        
        // Act & Assert: перемикаємо назад
        dao.toggleFavorite(id);
        assertFalse(dao.findById(id).isFavorite());
    }

    @Test
    @Order(8)
    @DisplayName("Тест 8: Перевірка порожнього списку обраних")
    void testGetFavorites_EmptyList() {
        // Arrange: створюємо нотатки без позначки обраної
        Note note1 = new Note("Звичайна нотатка", "Текст");
        dao.save(note1);
        
        // Act
        List<Note> favorites = dao.getFavorites();
        
        // Assert
        assertTrue(favorites.isEmpty(), 
            "Список обраних повинен бути порожнім");
    }
}
