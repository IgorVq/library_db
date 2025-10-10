package cda.bibliotheque.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import cda.bibliotheque.modele.Book;
import cda.bibliotheque.modele.Editor;

public class EditorDAO {
    private Connection connection;
    private final DistributeDAO distributeDAO = new DistributeDAO();

    public EditorDAO() {
        this.connection = DatabaseConnection.getConnection();
    }

    public List<Editor> getAllEditors() {
        List<Editor> editors = new ArrayList<>();
        String query = "SELECT id, label, created_at FROM editor";

        try (Statement stmt = connection.createStatement();
             ResultSet rs = stmt.executeQuery(query)) {
            while (rs.next()) {
                List<Book> books = distributeDAO.getBooksByEditor(rs.getInt("id"));
                editors.add(new Editor(
                    rs.getInt("id"),
                    rs.getString("label"),
                    rs.getDate("created_at"),
                    books
                ));
            }
        } catch (SQLException e) {
            System.err.println("Failed to retrieve editors: " + e.getMessage());
        }
        return editors;
    }

    public void addEditor(Editor editor) {
        String query = "INSERT INTO editor (label, created_at) VALUES (?, ?)";
        try(PreparedStatement pstmt = connection.prepareStatement(query)) {
            pstmt.setString(1, editor.getLabel());
            pstmt.setDate(2, java.sql.Date.valueOf(editor.getCreationDate()));
            int rowsAffected = pstmt.executeUpdate();
            System.out.println(rowsAffected + " editor(s) added.");
        } catch (SQLException e) {
            System.err.println("Failed to add editor: " + e.getMessage());
        }
    }

    public void updateEditor(Editor editor) {
        String query = "UPDATE editor SET label = ?, created_at = ? WHERE id = ?";
        try(PreparedStatement pstmt = connection.prepareStatement(query)) {
            pstmt.setString(1, editor.getLabel());
            pstmt.setDate(2, java.sql.Date.valueOf(editor.getCreationDate()));
            pstmt.setInt(3, editor.getId());
            int rowsAffected = pstmt.executeUpdate();
            if (rowsAffected == 0) {
                System.out.println("No editor found with ID: " + editor.getId());
            } else {
                System.out.println(rowsAffected + " editor(s) updated.");
            }
        } catch (SQLException e) {
            System.err.println("Failed to update editor: " + e.getMessage());
        }
    }

    public void deleteEditor(int editorId) {
        String query = "DELETE FROM editor WHERE id = ?";
        try(PreparedStatement pstmt = connection.prepareStatement(query)) {
            pstmt.setInt(1, editorId);
            int rowsAffected = pstmt.executeUpdate();
            if (rowsAffected == 0) {
                System.out.println("No editor found with ID: " + editorId);
            } else {
                System.out.println(rowsAffected + " editor(s) deleted.");
            }
        } catch (SQLException e) {
            System.err.println("Failed to delete editor: " + e.getMessage());
        }
    }
}
