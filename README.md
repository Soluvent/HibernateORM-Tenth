<sup>📒 Readme ver 1.0 28.11.2025 14:00<sup/>


# `Лабораторна робота` `№10` `Основи Hibernate ORM`

[![ReadMe](https://img.shields.io/badge/ReadMe-018EF5?logo=readme&logoColor=fff)](https://docs.google.com/document/d/1wwj66-vjQPf1GJhMPVXCnMQMlVniYY-g/edit)
[![](https://img.shields.io/badge/-@Soluvent-%23181717?style=round-square&logo=github)](https://github.com/Soluvent)
![IntelliJ IDEA](https://img.shields.io/badge/IntelliJIDEA-000000.svg?logo=intellij-idea&logoColor=white)
![Java](https://img.shields.io/badge/Java-C38330?style=flat&logo=openjdk&logoColor=white)
![Maven](https://img.shields.io/badge/Maven-C71A36?style=flat&logo=apachemaven&logoColor=white)
![Hibernate](https://img.shields.io/badge/Hibernate-59666C?style=flat&logo=hibernate&logoColor=white)
![H2](https://img.shields.io/badge/H2-003545?style=flat&logo=database&logoColor=white)
[![Version: 1.0](https://img.shields.io/badge/Version-1.0-blue.svg)](#)

## `📝 Завдання `
### Система управління нотатками з Hibernate (Варіант 6)
  - [x] Створити Maven-проєкт з Hibernate та H2 базою даних
  - [x] Реалізувати сутність Note з JPA-анотаціями
  - [x] Реалізувати DAO з CRUD-операціями
  - [x] **Завдання 6**: Додати функцію позначення нотаток як обраних
  - [x] Реалізувати метод markAsFavorite для зміни поля favorite
  - [x] Реалізувати метод getFavorites для вибірки обраних нотаток
  - [x] Написати модульні тести JUnit 5

## `🧠 Mindmap `
```mermaid
graph LR;
    A[Hibernate ORM]:::task1 --> B[SessionFactory]:::step1
    B --> C[Session]:::step1
    C --> D[Transaction]:::step1
    D --> E[Entity mapping]:::step1
    E --> F[HQL запити]:::step1
    
    classDef task1 fill:#C8E6C9,stroke:#66BB6A,stroke-width:3px,rx:20,ry:20,color:#1B5E20
    classDef step1 fill:#F1F8F4,stroke:#81C784,stroke-width:2px,rx:16,ry:16,color:#2E7D32
```
```mermaid
graph LR;
    A[Entity Note]:::task2 --> B[id - Primary Key]:::step2
    B --> C[title, content]:::step2
    C --> D[createdAt]:::step2
    D --> E[favorite - Boolean]:::step2
    E --> F[JPA анотації]:::step2
    
    classDef task2 fill:#B3E5FC,stroke:#4FC3F7,stroke-width:3px,rx:20,ry:20,color:#01579B
    classDef step2 fill:#E1F5FE,stroke:#4DD0E1,stroke-width:2px,rx:16,ry:16,color:#0277BD
```
```mermaid
graph LR;
    A[NoteDao]:::task3 --> B[save, delete]:::step3
    B --> C[findById, getAll]:::step3
    C --> D[markAsFavorite]:::step3
    D --> E[getFavorites]:::step3
    E --> F[countFavorites]:::step3
    
    classDef task3 fill:#A5D6A7,stroke:#4CAF50,stroke-width:3px,rx:20,ry:20,color:#1B5E20
    classDef step3 fill:#F1F8F4,stroke:#66BB6A,stroke-width:2px,rx:16,ry:16,color:#2E7D32
```
```mermaid
graph LR;
    A[JUnit 5 Тести]:::task4 --> B[testMarkAsFavorite]:::step4
    B --> C[testNoDuplication]:::step4
    C --> D[testGetFavorites]:::step4
    D --> E[testUnmarkFavorite]:::step4
    E --> F[testToggleFavorite]:::step4
    
    classDef task4 fill:#80DEEA,stroke:#26C6DA,stroke-width:3px,rx:20,ry:20,color:#006064
    classDef step4 fill:#E0F7FA,stroke:#4DD0E1,stroke-width:2px,rx:16,ry:16,color:#00838F
```

## `🛠️ Реалізація коду `

## Конфігурація Maven (pom.xml)

### **Налаштування проєкту**
> [!NOTE]
> Проєкт використовує Java 17 та Maven. Додано залежності Hibernate 6.5.2, H2 Database та JUnit 5 для тестування.

<h4 align="wide">

```xml
<?xml version="1.0" encoding="UTF-8"?>
<project xmlns="http://maven.apache.org/POM/4.0.0">
    <modelVersion>4.0.0</modelVersion>
    <groupId>ua.edu.opu</groupId>
    <artifactId>NoteManager</artifactId>
    <version>1.0</version>

    <properties>
        <maven.compiler.source>17</maven.compiler.source>
        <maven.compiler.target>17</maven.compiler.target>
    </properties>

    <dependencies>
        <dependency>
            <groupId>org.hibernate.orm</groupId>
            <artifactId>hibernate-core</artifactId>
            <version>6.5.2.Final</version>
        </dependency>
        <dependency>
            <groupId>com.h2database</groupId>
            <artifactId>h2</artifactId>
            <version>2.3.232</version>
        </dependency>
        <dependency>
            <groupId>org.junit.jupiter</groupId>
            <artifactId>junit-jupiter-api</artifactId>
            <version>5.10.2</version>
            <scope>test</scope>
        </dependency>
    </dependencies>
</project>
```

</h4>

## hibernate.cfg.xml - Конфігурація Hibernate

### **Налаштування підключення до бази даних**
> [!NOTE]
> Файл конфігурації визначає параметри підключення до H2, діалект SQL та правила автоматичного створення схеми. Увімкнено виведення SQL-запитів для налагодження.

<h4 align="wide">

```xml
<?xml version='1.0' encoding='utf-8'?>
<!DOCTYPE hibernate-configuration PUBLIC
        "-//Hibernate/Hibernate Configuration DTD 3.0//EN"
        "http://hibernate.sourceforge.net/hibernate-configuration-3.0.dtd">
<hibernate-configuration>
    <session-factory>
        <property name="hibernate.connection.driver_class">org.h2.Driver</property>
        <property name="hibernate.connection.url">jdbc:h2:./database/notesdb</property>
        <property name="hibernate.dialect">org.hibernate.dialect.H2Dialect</property>
        <property name="hibernate.hbm2ddl.auto">update</property>
        <property name="hibernate.show_sql">true</property>
        <property name="hibernate.format_sql">true</property>
        <mapping class="ua.edu.opu.model.Note"/>
    </session-factory>
</hibernate-configuration>
```

</h4>

## Note.java - Сутність з полем favorite

### **JPA-анотації та поле обраних (Завдання 6)**
> [!NOTE]
> Клас Note відображає таблицю notes у базі даних. Поле favorite типу Boolean визначає, чи є нотатка обраною. За замовчуванням встановлюється false.

<h4 align="wide">

```java
@Entity
@Table(name = "notes")
public class Note {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String title;

    @Column(length = 1000)
    private String content;

    private LocalDateTime createdAt;

    // Завдання 6: поле для позначення обраної нотатки
    @Column(nullable = false)
    private Boolean favorite = false;

    public Note(String title, String content) {
        this.title = title;
        this.content = content;
        this.createdAt = LocalDateTime.now();
        this.favorite = false;
    }

    public boolean isFavorite() {
        return favorite != null && favorite;
    }
    
    // Гетери і сетери...
}
```

</h4>

## NoteDao.java - Методи для обраних нотаток

### **Реалізація markAsFavorite (Завдання 6)**
> [!NOTE]
> Метод markAsFavorite змінює значення поля favorite на true для нотатки із заданим ID. Використовується транзакція для забезпечення цілісності даних.

<h4 align="wide">

```java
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
        return false;
    }
}
```

</h4>

### **Реалізація getFavorites (Завдання 6)**
> [!NOTE]
> Метод getFavorites повертає список лише обраних нотаток. Використовується HQL-запит з фільтрацією за полем favorite.

<h4 align="wide">

```java
public List<Note> getFavorites() {
    try (Session session = HibernateUtil.getSessionFactory().openSession()) {
        return session.createQuery(
            "from Note where favorite = true", 
            Note.class
        ).list();
    }
}
```

</h4>

## FavoriteNotesTest.java - Модульні тести

### **Тест 1: Перевірка встановлення прапорця**
> [!NOTE]
> Тест перевіряє, що метод markAsFavorite коректно змінює значення поля favorite з false на true.

<h4 align="wide">

```java
@Test
@DisplayName("Тест 1: Перевірка встановлення прапорця favorite на true")
void testMarkAsFavorite_SetsFlag() {
    Note note = new Note("Тестова нотатка", "Вміст");
    dao.save(note);
    
    assertFalse(dao.findById(note.getId()).isFavorite());
    
    boolean result = dao.markAsFavorite(note.getId());
    
    assertTrue(result);
    assertTrue(dao.findById(note.getId()).isFavorite());
}
```

</h4>

### **Тест 2: Відсутність дублювання**
> [!NOTE]
> Тест перевіряє, що повторний виклик markAsFavorite не створює дублікатів і не викликає помилок.

<h4 align="wide">

```java
@Test
@DisplayName("Тест 2: Перевірка відсутності дублювання")
void testMarkAsFavorite_NoDuplication() {
    Note note = new Note("Нотатка", "Текст");
    dao.save(note);
    
    dao.markAsFavorite(note.getId());
    dao.markAsFavorite(note.getId());  // Повторний виклик
    
    List<Note> favorites = dao.getFavorites();
    assertEquals(1, favorites.size());  // Без дублювання
}
```

</h4>

### **Тест 3: Вибірка лише обраних**
> [!NOTE]
> Тест перевіряє, що метод getFavorites повертає лише нотатки з прапорцем favorite=true.

<h4 align="wide">

```java
@Test
@DisplayName("Тест 3: Вибірка лише обраних нотаток")
void testGetFavorites_ReturnsOnlyFavorites() {
    Note note1 = new Note("Звичайна", "Текст");
    Note note2 = new Note("Обрана", "Текст");
    dao.save(note1);
    dao.save(note2);
    
    dao.markAsFavorite(note2.getId());
    
    List<Note> favorites = dao.getFavorites();
    
    assertEquals(1, favorites.size());
    assertTrue(favorites.get(0).isFavorite());
}
```
### Консольний вивід

```
===========================================
  СИСТЕМА УПРАВЛІННЯ НОТАТКАМИ (Hibernate)
===========================================

--- ГОЛОВНЕ МЕНЮ ---
1. Додати нотатку
2. Переглянути всі нотатки
3. Переглянути обрані нотатки ★
4. Позначити як обрану
5. Зняти позначку обраної
6. Видалити нотатку
7. Додати тестові дані
0. Вихід
Ваш вибір: 7

Додавання тестових даних...
Тестові дані успішно додано!
Додано 5 нотаток, з них 2 позначено як обрані ★

--- Список усіх нотаток ---
1: Список покупок (2025-11-28T14:00:00)
2: Ідеї для проєкту ★ (2025-11-28T14:00:01)
3: Важлива зустріч ★ (2025-11-28T14:00:02)
4: Рецепт борщу (2025-11-28T14:00:03)
5: Навчальні цілі (2025-11-28T14:00:04)
Всього: 5 нотаток
Обраних: 2 ★
```
### Структура проєкту

```
lab10_hibernate/
├── pom.xml
├── src/
│   ├── main/
│   │   ├── java/ua/edu/opu/
│   │   │   ├── Main.java
│   │   │   ├── model/
│   │   │   │   └── Note.java
│   │   │   ├── dao/
│   │   │   │   └── NoteDao.java
│   │   │   └── util/
│   │   │       └── HibernateUtil.java
│   │   └── resources/
│   │       └── hibernate.cfg.xml
│   └── test/
│       └── java/ua/edu/opu/
│           └── FavoriteNotesTest.java
└── database/
    └── notesdb.mv.db (створюється автоматично)
```
