package cda.bibliotheque.modele;

import java.time.LocalDate;
import java.util.Date;

public class Editor {
    private int id;
    private String label;
    private LocalDate creationDate;

    public Editor() {
    }

    public Editor(int id, String label, LocalDate creationDate) {
        this.id = id;
        this.label = label;
        this.creationDate = creationDate;
    }

    public Editor(int id, String label, Date creationDate) {
        this.id = id;
        this.label = label;
        this.creationDate = ((java.sql.Date) creationDate).toLocalDate();
    }

    public Editor(int id, String label, String author, Date creationDate) {
        this.id = id;
        this.label = label;
        this.creationDate = ((java.sql.Date) creationDate).toLocalDate();
    }

    public int getId() {
        return id;
    }

    public String getLabel() {
        return label;
    }

    public void setLabel(String label) {
        this.label = label;
    }
    
    public LocalDate getCreationDate() {
        return creationDate;
    }

    public void setCreationDate(Date creationDate) {
        this.creationDate = ((java.sql.Date) creationDate).toLocalDate();
    }

    public void setCreationDate(LocalDate creationDate) {
        this.creationDate = creationDate;
    }
}
