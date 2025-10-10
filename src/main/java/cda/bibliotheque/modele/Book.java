package cda.bibliotheque.modele;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class Book {
    private int id;
    private String title;
    private LocalDate releaseDate;
    private boolean available;
    private List<Author> authors = new ArrayList<>();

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

    public Book(int id, String title, Date releaseDate, Boolean available, List<Author> authors) {
        this.id = id;
        this.title = title;
        this.releaseDate = ((java.sql.Date) releaseDate).toLocalDate();
        this.available = available;
        this.authors = authors;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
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

    public String toStringAuthors() {
        String authorsString = "";
        for (Author a : authors) {
            authorsString = authorsString + a.toString() + "\n";
        }
        return authorsString;
    }

    public List<Author> getAuthors() {
        return authors;
    }

    public void setAuthors(List<Author> authors) {
        this.authors = authors;
    }
}
