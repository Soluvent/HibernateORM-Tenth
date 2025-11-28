package ua.edu.opu.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

/**
 * Сутність Note представляє нотатку в системі.
 * Містить поле favorite для позначення обраних нотаток (Завдання 6).
 */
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

    /**
     * Поле для позначення нотатки як обраної (Завдання 6).
     * За замовчуванням встановлюється false.
     */
    @Column(nullable = false)
    private Boolean favorite = false;

    public Note() {}

    public Note(String title, String content) {
        this.title = title;
        this.content = content;
        this.createdAt = LocalDateTime.now();
        this.favorite = false;
    }

    // Гетери і сетери
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

    public Boolean getFavorite() {
        return favorite;
    }

    public void setFavorite(Boolean favorite) {
        this.favorite = favorite;
    }

    /**
     * Перевіряє, чи є нотатка обраною.
     * @return true, якщо нотатка позначена як обрана
     */
    public boolean isFavorite() {
        return favorite != null && favorite;
    }

    @Override
    public String toString() {
        String star = isFavorite() ? " ★" : "";
        return id + ": " + title + star + " (" + createdAt + ")";
    }
}
