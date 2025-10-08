package cda.bibliotheque.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;
import cda.bibliotheque.modele.Client;

public class ClientDAO {
    private Connection connection;

    public ClientDAO() {
        this.connection = DatabaseConnection.getConnection();
    }

    public List<Client> getAllClients() {
        List<Client> clients = new ArrayList<>();
        String query = "SELECT id, lastname, firstname, email FROM client";

        try (Statement stmt = connection.createStatement();
             ResultSet rs = stmt.executeQuery(query)) {

            while (rs.next()) {
                clients.add(new Client(
                    rs.getInt("id"),
                    rs.getString("lastname"),
                    rs.getString("firstname"),
                    rs.getString("email")
                ));
            }
        } catch (SQLException e) {
            System.err.println("Failed to retrieve clients: " + e.getMessage());
        }
        return clients;
    }

    public void addClient(Client client) {
        String query = "INSERT INTO client (lastname, firstname, email) VALUES (?, ?, ?)";
        try(PreparedStatement pstmt = connection.prepareStatement(query)) {
            pstmt.setString(1, client.getLastname());
            pstmt.setString(2, client.getFirstname());
            pstmt.setString(3, client.getEmail());
            int rowsAffected = pstmt.executeUpdate();
            System.out.println(rowsAffected + " client(s) added.");
        } catch (SQLException e) {
            System.err.println("Failed to add client: " + e.getMessage());
        }
    }

    public void updateClient(Client client) {
        String query = "UPDATE client SET lastname = ?, firstname = ?, email = ? WHERE id = ?";
        try(PreparedStatement pstmt = connection.prepareStatement(query)) {
            pstmt.setString(1, client.getLastname());
            pstmt.setString(2, client.getFirstname());
            pstmt.setString(3, client.getEmail());
            pstmt.setInt(4, client.getId());
            int rowsAffected = pstmt.executeUpdate();
            if (rowsAffected == 0) {
                System.out.println("No client found with ID: " + client.getId());
            } else {
                System.out.println(rowsAffected + " client(s) updated.");
            }
        } catch (SQLException e) {
            System.err.println("Failed to update client: " + e.getMessage());
        }
    }

    public void deleteClient(int clientId) {
        String query = "DELETE FROM client WHERE id = ?";
        try(PreparedStatement pstmt = connection.prepareStatement(query)) {
            pstmt.setInt(1, clientId);
            int rowsAffected = pstmt.executeUpdate();
            if (rowsAffected == 0) {
                System.out.println("No client found with ID: " + clientId);
            } else {
                System.out.println(rowsAffected + " client(s) deleted.");
            }
        } catch (SQLException e) {
            System.err.println("Failed to delete client: " + e.getMessage());
        }
    }
}
