package cda.bibliotheque.modele;

import java.time.LocalDate;
import java.util.Date;

public class Book {
    private int id;
    private String title;
    private LocalDate releaseDate;
    private Boolean available;

    public Book() {
    }

    public Book(int id, String title, LocalDate releaseDate, Boolean available) {
        this.id = id;
        this.title = title;
        this.releaseDate = releaseDate;
        this.available = available;
    }

    public Book(int id, String title, Date releaseDate, Boolean available) {
        this.id = id;
        this.title = title;
        this.releaseDate = ((java.sql.Date) releaseDate).toLocalDate();
        this.available = available;
    }

    public Book(int id, String title, String author, Date releaseDate, Boolean available) {
        this.id = id;
        this.title = title;
        this.releaseDate = ((java.sql.Date) releaseDate).toLocalDate();
        this.available = available;
    }

    public int getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public LocalDate getReleaseDate() {
        return releaseDate;
    }

    public void setReleaseDate(LocalDate releaseDate) {
        this.releaseDate = releaseDate;
    }

    public void setReleaseDate(Date releaseDate) {
        this.releaseDate = ((java.sql.Date) releaseDate).toLocalDate();
    }

    public Boolean getAvailable() {
        return available;
    }

    public void setAvailable(Boolean available) {
        this.available = available;
    }
}
