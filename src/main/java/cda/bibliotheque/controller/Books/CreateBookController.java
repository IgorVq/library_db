package cda.bibliotheque.controller.Books;

import java.io.IOException;

import cda.bibliotheque.App;
import cda.bibliotheque.dao.BookDAO;
import cda.bibliotheque.modele.Book;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.CheckBox;
import javafx.scene.control.DatePicker;
import javafx.scene.control.TextField;

public class CreateBookController {

    @FXML
    private DatePicker inputReleaseDate;

    @FXML
    private TextField inputTitle;

    @FXML
    private CheckBox inputAvailable;

    private final BookDAO bookDAO = new BookDAO();

    @FXML
    void submit(ActionEvent event) throws IOException {
        Book book = new Book();
        book.setReleaseDate(inputReleaseDate.getValue());
        book.setTitle(inputTitle.getText());
        book.setAvailable(inputAvailable.isSelected());
        bookDAO.addBook(book);
        App.setRoot("books/books");
    }

    @FXML private void abort() throws IOException {
        App.setRoot("books/books");
    }

}