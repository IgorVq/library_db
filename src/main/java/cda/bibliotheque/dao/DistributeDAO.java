package cda.bibliotheque.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.util.ArrayList;
import java.util.List;

import cda.bibliotheque.modele.Book;

public class DistributeDAO {
    private Connection connection;

    public DistributeDAO() {
        this.connection = DatabaseConnection.getConnection();
    }

    public List<Book> getBooksByEditor(int editorId) {
        String query = "SELECT b.id, b.title, b.release_date, b.isAvailable " +
                       "FROM books b " +
                       "INNER JOIN distribute d ON b.id = d.book_id " +
                       "WHERE d.editor_id = ?";
        List<Book> books = new ArrayList<>();
        try {
            PreparedStatement pstmt = connection.prepareStatement(query);
            pstmt.setInt(1, editorId);
            var rs = pstmt.executeQuery();
            while (rs.next()) {
                books.add(new Book(
                    rs.getInt("id"),
                    rs.getString("title"),
                    rs.getDate("release_date"),
                    rs.getBoolean("isAvailable")
                ));
            }
        } catch (Exception e) {
            System.err.println("Failed to retrieve books for editor ID " + editorId + ": " + e.getMessage());
        }
        return books;
    }
    
}
