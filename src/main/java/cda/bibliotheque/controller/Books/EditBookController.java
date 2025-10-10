package cda.bibliotheque.controller.Books;

import java.io.IOException;
import java.util.List;

import cda.bibliotheque.App;
import cda.bibliotheque.dao.AuthorDAO;
import cda.bibliotheque.dao.BookDAO;
import cda.bibliotheque.modele.Author;
import cda.bibliotheque.modele.Book;
import javafx.beans.property.ObjectProperty;
import javafx.beans.property.SimpleObjectProperty;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.CheckBox;
import javafx.scene.control.DatePicker;
import javafx.scene.control.ListView;
import javafx.scene.control.MultipleSelectionModel;
import javafx.scene.control.TextField;

public class EditBookController {
    private final ObjectProperty<Book> book = new SimpleObjectProperty<>();
    private final BookDAO bookDAO = new BookDAO();
    private final AuthorDAO authorDAO = new AuthorDAO();

    @FXML
    private DatePicker inputReleaseDate;

    @FXML
    private TextField inputTitle;

    @FXML
    private ListView<Author> inputAuthors;

    @FXML
    private CheckBox inputAvailable;

    @FXML
    void submit(ActionEvent event) throws IOException {
        Book newBook = book.get();
        newBook.setReleaseDate(inputReleaseDate.getValue());
        newBook.setTitle(inputTitle.getText());
        newBook.setAvailable(inputAvailable.isSelected());
        newBook.setAuthors(inputAuthors.getSelectionModel().getSelectedItems());
        bookDAO.updateBook(newBook);
        App.setRoot("books/books");
    }

    @FXML private void abort() throws IOException {
        App.setRoot("books/books");
    }

    @FXML
    public void initialize() {
        List<Author> authors = authorDAO.getAllAuthors();
        inputAuthors.getItems().setAll(authors);
        inputAuthors.getSelectionModel().setSelectionMode(javafx.scene.control.SelectionMode.MULTIPLE);
        book.addListener((obs, oldBook, newBook) -> {
            MultipleSelectionModel<Author> selectionModel = inputAuthors.getSelectionModel();
            selectionModel.clearSelection();
            for (Author author : newBook.getAuthors()) {
                int index = inputAuthors.getItems().indexOf(author);
                if (index >= 0) {
                    selectionModel.select(index);
                }
            }
            inputAvailable.setSelected(newBook.getAvailable());
            inputReleaseDate.setValue(newBook.getReleaseDate());
            inputTitle.setText(newBook.getTitle());
        });
    }

    public EditBookController() {
    }

    public void setBook(Book book) {
        this.book.set(book);
    }

    public void setAuthors(java.util.List<Author> authors) {
        this.inputAuthors.getItems().setAll(authors);
        this.inputAuthors.getSelectionModel().setSelectionMode(javafx.scene.control.SelectionMode.MULTIPLE);
    }
}