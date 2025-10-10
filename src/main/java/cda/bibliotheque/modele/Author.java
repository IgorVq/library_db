package cda.bibliotheque.modele;

import java.time.LocalDate;
import java.util.Date;

public class Author {
    private int id;
    private String lastname;
    private String firstname;
    private LocalDate born_at;

    public Author() {
    }

    public Author(int id, String lastname, String firstname, LocalDate born_at) {
        this.id = id;
        this.lastname = lastname;
        this.firstname = firstname;
        this.born_at = born_at;
    }

    public Author(int id, String lastname, String firstname, Date born_at) {
        this.id = id;
        this.lastname = lastname;
        this.firstname = firstname;
        this.born_at = ((java.sql.Date) born_at).toLocalDate();
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getLastname() {
        return lastname;
    }

    public void setLastname(String lastname) {
        this.lastname = lastname;
    }

    public String getFirstname() {
        return firstname;
    }

    public void setFirstname(String firstname) {
        this.firstname = firstname;
    }

    public LocalDate getBorn_at() {
        return born_at;
    }

    public Date getBorn_at_date() {
        return java.sql.Date.valueOf(born_at);
    }

    public void setBorn_at(LocalDate born_at) {
        this.born_at = born_at;
    }

    public void setBorn_at(Date born_at) {
        this.born_at = ((java.sql.Date) born_at).toLocalDate();
    }

    public String toStringAuthor(Author author) {
        return author.getFirstname() + " " + author.getLastname();
    }

    @Override
    public String toString() {
        return firstname + " " + lastname;
    }
    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        Author other = (Author) obj;
        return this.id == other.id; // ou compare le nom si pas d'id
    }

}
