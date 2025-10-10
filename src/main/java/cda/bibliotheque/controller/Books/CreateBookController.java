package cda.bibliotheque.controller.Books;

import java.io.IOException;
import java.util.List;

import cda.bibliotheque.App;
import cda.bibliotheque.dao.AuthorDAO;
import cda.bibliotheque.dao.BookDAO;
import cda.bibliotheque.modele.Author;
import cda.bibliotheque.modele.Book;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.CheckBox;
import javafx.scene.control.DatePicker;
import javafx.scene.control.ListView;
import javafx.scene.control.TextField;

public class CreateBookController {

    @FXML
    private DatePicker inputReleaseDate;

    @FXML
    private TextField inputTitle;

    @FXML
    private ListView<Author> inputAuthors;

    @FXML
    private CheckBox inputAvailable;

    private final BookDAO bookDAO = new BookDAO();
    private final AuthorDAO authorDAO = new AuthorDAO();

    @FXML
    public void initialize() {
        List<Author> authors = authorDAO.getAllAuthors();
        inputAuthors.getItems().setAll(authors);
        inputAuthors.getSelectionModel().setSelectionMode(javafx.scene.control.SelectionMode.MULTIPLE);
    }

    @FXML
    void submit(ActionEvent event) throws IOException {
        Book book = new Book();
        book.setReleaseDate(inputReleaseDate.getValue());
        book.setTitle(inputTitle.getText());
        book.setAvailable(inputAvailable.isSelected());
        book.setAuthors(inputAuthors.getSelectionModel().getSelectedItems());
        bookDAO.addBook(book);
        App.setRoot("books/books");
    }

    @FXML private void abort() throws IOException {
        App.setRoot("books/books");
    }

}