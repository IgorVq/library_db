package cda.bibliotheque.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import cda.bibliotheque.modele.Author;
import cda.bibliotheque.modele.Book;

public class BookDAO {
    private Connection connection;
    private final WriteDAO writeDAO = new WriteDAO();
    private final AuthorDAO authorDAO = new AuthorDAO();

    public BookDAO() {
        this.connection = DatabaseConnection.getConnection();
    }

    public List<Book> getAllBooks() {
        List<Book> books = new ArrayList<>();
        String query = "SELECT id, title, release_date, isAvailable FROM books";

        try (Statement stmt = connection.createStatement();
             ResultSet rs = stmt.executeQuery(query)) {

            while (rs.next()) {
                List<Author> authors = authorDAO.getAuthorByBook(rs.getInt("id"));
                books.add(new Book(
                    rs.getInt("id"),
                    rs.getString("title"),
                    rs.getDate("release_date"),
                    rs.getBoolean("isAvailable"),
                    authors
                ));
            }
        } catch (SQLException e) {
            System.err.println("Failed to retrieve books: " + e.getMessage());
        }
        return books;
    }

    public void addBook(Book book) {
        String query = "INSERT INTO books (title, release_date, isAvailable) VALUES (?, ?, ?)";
        try(PreparedStatement pstmt = connection.prepareStatement(query)) {
            pstmt.setString(1, book.getTitle());
            pstmt.setDate(2, java.sql.Date.valueOf(book.getReleaseDate()));
            pstmt.setBoolean(3, book.getAvailable());
            int rowsAffected = pstmt.executeUpdate();
            Book lastInsertedBook = getLastBookInserted();
            for (Author auth : book.getAuthors()) {
                writeDAO.insert(auth.getId(), lastInsertedBook.getId());
            }
            System.out.println(rowsAffected + " book(s) added.");
        } catch (SQLException e) {
            System.err.println("Failed to add book: " + e.getMessage());
        }
    }

    public void updateBook(Book book) {
        String query = "UPDATE books SET title = ?, release_date = ?, isAvailable = ? WHERE id = ?";
        try(PreparedStatement pstmt = connection.prepareStatement(query)) {
            pstmt.setString(1, book.getTitle());
            pstmt.setDate(2, java.sql.Date.valueOf(book.getReleaseDate()));
            pstmt.setBoolean(3, book.getAvailable());
            pstmt.setInt(4, book.getId());
            int rowsAffected = pstmt.executeUpdate();
            writeDAO.deleteByBookId(book.getId());
            for (Author auth : book.getAuthors()) {
                writeDAO.insert(auth.getId(), book.getId());
            }
            if (rowsAffected == 0) {
                System.out.println("No book found with ID: " + book.getId());
            } else {
                System.out.println(rowsAffected + " book(s) updated.");
            }
        } catch (SQLException e) {
            System.err.println("Failed to update book: " + e.getMessage());
        }
    }

    public void deleteBook(int bookId) {
        String query = "DELETE FROM books WHERE id = ?";
        try(PreparedStatement pstmt = connection.prepareStatement(query)) {
            pstmt.setInt(1, bookId);
            int rowsAffected = pstmt.executeUpdate();
            if (rowsAffected == 0) {
                System.out.println("No book found with ID: " + bookId);
            } else {
                System.out.println(rowsAffected + " book(s) deleted.");
            }
        } catch (SQLException e) {
            System.err.println("Failed to delete book: " + e.getMessage());
        }
    }

    public Book getLastBookInserted() {
        String SQL = "SELECT id, title, release_date, isAvailable FROM books ORDER BY id DESC LIMIT 1";
        Book book = new Book();
        try (Statement stmt = connection.createStatement();
             ResultSet rs = stmt.executeQuery(SQL)) {
            while (rs.next()) {
                book.setId(rs.getInt("id"));
                book.setTitle(rs.getString("title"));
                book.setReleaseDate(rs.getDate("release_date").toLocalDate());
                book.setAvailable(rs.getBoolean("isAvailable"));
            }
        } catch (SQLException e) {
            System.err.println("Failed to retrieve the last inserted book: " + e.getMessage());
        }
        return book;
    }
}
