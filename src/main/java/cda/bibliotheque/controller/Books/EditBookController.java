package cda.bibliotheque.controller.Books;

import java.io.IOException;

import cda.bibliotheque.App;
import cda.bibliotheque.dao.BookDAO;
import cda.bibliotheque.modele.Book;
import javafx.beans.property.ObjectProperty;
import javafx.beans.property.SimpleObjectProperty;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.CheckBox;
import javafx.scene.control.DatePicker;
import javafx.scene.control.TextField;

public class EditBookController {
    private final ObjectProperty<Book> book = new SimpleObjectProperty<>();
    private final BookDAO bookDAO = new BookDAO();

    @FXML
    private DatePicker inputReleaseDate;

    @FXML
    private TextField inputTitle;

    @FXML
    private CheckBox inputAvailable;

    @FXML
    void submit(ActionEvent event) throws IOException {
        Book newBook = book.get();
        newBook.setReleaseDate(inputReleaseDate.getValue());
        newBook.setTitle(inputTitle.getText());
        newBook.setAvailable(inputAvailable.isSelected());
        bookDAO.updateBook(newBook);
        App.setRoot("books/books");
    }

    @FXML private void abort() throws IOException {
        App.setRoot("books/books");
    }

    @FXML
    public void initialize() {
        book.addListener((obs, oldBook, newBook) -> {
            if (newBook != null) {
                inputTitle.setText(newBook.getTitle());
                inputReleaseDate.setValue(newBook.getReleaseDate());
                inputAvailable.setSelected(newBook.getAvailable());
            }
        });
    }

    public EditBookController() {
    }

    public void setBook(Book book) {
        this.book.set(book);
    }
}