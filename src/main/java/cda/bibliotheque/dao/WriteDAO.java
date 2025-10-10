package cda.bibliotheque.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;

public class WriteDAO {
    private Connection connection;

    public WriteDAO() {
        this.connection = DatabaseConnection.getConnection();
    }

    public void insert(int authorId, int bookId) {
        String query = "INSERT INTO writes (book_id, author_id) VALUES (?, ?)";
        try(PreparedStatement pstmt = connection.prepareStatement(query)) {
            pstmt.setInt(1, bookId);
            pstmt.setInt(2, authorId);
            int rowsAffected = pstmt.executeUpdate();
            System.out.println(rowsAffected + " relation(s) added.");
        } catch (Exception e) {
            System.err.println("Failed to add relation: " + e.getMessage());
        }
    }

    public void deleteByBookId(int bookId) {
        String query = "DELETE FROM writes WHERE book_id = ?";
        try(PreparedStatement pstmt = connection.prepareStatement(query)) {
            pstmt.setInt(1, bookId);
            int rowsAffected = pstmt.executeUpdate();
            System.out.println(rowsAffected + " relation(s) deleted.");
        } catch (Exception e) {
            System.err.println("Failed to delete relation: " + e.getMessage());
        }
    }
}
