package cda.bibliotheque.controller.Clients;

import java.io.IOException;
import cda.bibliotheque.App;
import cda.bibliotheque.dao.ClientDAO;
import cda.bibliotheque.modele.Client;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.TextField;

public class CreateClientController {

    @FXML
    private TextField inputMail;

    @FXML
    private TextField inputFirstName;

    @FXML
    private TextField inputLastName;

    private final ClientDAO clientDAO = new ClientDAO();


    @FXML
    void submit(ActionEvent event) throws IOException {
        Client client = new Client();
        client.setFirstname(inputFirstName.getText());
        client.setLastname(inputLastName.getText());
        client.setEmail(inputMail.getText());
        clientDAO.addClient(client);
        App.setRoot("clients/clients");
    }

    @FXML private void abort() throws IOException {
        App.setRoot("clients/clients");
    }

}