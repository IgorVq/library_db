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

public class AuthorDAO {
    private Connection connection;

    public AuthorDAO() {
        this.connection = DatabaseConnection.getConnection();
    }

    public List<Author> getAllAuthors() {
        List<Author> authors = new ArrayList<>();
        String query = "SELECT id, lastname, firstname, born_at FROM author";

        try (Statement stmt = connection.createStatement();
             ResultSet rs = stmt.executeQuery(query)) {

            while (rs.next()) {
                authors.add(new Author(
                    rs.getInt("id"),
                    rs.getString("lastname"),
                    rs.getString("firstname"),
                    rs.getDate("born_at")
                ));
            }
        } catch (SQLException e) {
            System.err.println("Failed to retrieve authors: " + e.getMessage());
        }
        return authors;
    }

    public void addAuthor(Author author) {
        String query = "INSERT INTO author (lastname, firstname, born_at) VALUES (?, ?, ?)";
        try(PreparedStatement pstmt = connection.prepareStatement(query)) {
            pstmt.setString(1, author.getLastname());
            pstmt.setString(2, author.getFirstname());
            pstmt.setDate(3, java.sql.Date.valueOf(author.getBorn_at()));
            int rowsAffected = pstmt.executeUpdate();
            System.out.println(rowsAffected + " author(s) added.");
        } catch (SQLException e) {
            System.err.println("Failed to add author: " + e.getMessage());
        }
    }

    public void updateAuthor(Author author) {
        String query = "UPDATE author SET lastname = ?, firstname = ?, born_at = ? WHERE id = ?";
        try(PreparedStatement pstmt = connection.prepareStatement(query)) {
            pstmt.setString(1, author.getLastname());
            pstmt.setString(2, author.getFirstname());
            pstmt.setDate(3, java.sql.Date.valueOf(author.getBorn_at()));
            pstmt.setInt(4, author.getId());
            int rowsAffected = pstmt.executeUpdate();
            if (rowsAffected == 0) {
                System.out.println("No author found with ID: " + author.getId());
            } else {
                System.out.println(rowsAffected + " author(s) updated.");
            }
        } catch (SQLException e) {
            System.err.println("Failed to update author: " + e.getMessage());
        }
    }

    public void deleteAuthor(int authorId) {
        String query = "DELETE FROM author WHERE id = ?";
        try(PreparedStatement pstmt = connection.prepareStatement(query)) {
            pstmt.setInt(1, authorId);
            int rowsAffected = pstmt.executeUpdate();
            if (rowsAffected == 0) {
                System.out.println("No author found with ID: " + authorId);
            } else {
                System.out.println(rowsAffected + " author(s) deleted.");
            }
        } catch (SQLException e) {
            System.err.println("Failed to delete author: " + e.getMessage());
        }
    }

    public List<Author> getAuthorByBook(int bookId) {
        List<Author> authors = new ArrayList<>();
        String query = "SELECT a.id, a.lastname, a.firstname, a.born_at " +
                       "FROM author a " +
                       "INNER JOIN writes w ON a.id = w.author_id " +
                       "WHERE w.book_id = ?";

        try (PreparedStatement stmt = connection.prepareStatement(query)) {
            stmt.setInt(1, bookId);
            ResultSet rs = stmt.executeQuery();
            while (rs.next()) {
                authors.add(new Author(
                    rs.getInt("id"),
                    rs.getString("lastname"),
                    rs.getString("firstname"),
                    rs.getDate("born_at")
                ));
            }
        } catch (SQLException e) {
            System.err.println("Failed to retrieve authors for the book: " + e.getMessage());
        }
        return authors;
    }
}
