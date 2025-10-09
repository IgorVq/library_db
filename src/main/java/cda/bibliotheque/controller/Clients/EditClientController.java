package cda.bibliotheque.controller.Clients;

import java.io.IOException;
import cda.bibliotheque.App;
import cda.bibliotheque.dao.ClientDAO;
import cda.bibliotheque.modele.Client;
import javafx.beans.property.ObjectProperty;
import javafx.beans.property.SimpleObjectProperty;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.TextField;

public class EditClientController {
    private final ObjectProperty<Client> client = new SimpleObjectProperty<>();
    private final ClientDAO clientDAO = new ClientDAO();

    @FXML
    private TextField inputMail;

    @FXML
    private TextField inputFirstName;

    @FXML
    private TextField inputLastName;

    @FXML
    void submit(ActionEvent event) throws IOException {
        Client newClient = client.get();
        newClient.setEmail(inputMail.getText());
        newClient.setFirstname(inputFirstName.getText());
        newClient.setLastname(inputLastName.getText());
        clientDAO.updateClient(newClient);
        App.setRoot("clients/clients");
    }

    @FXML private void abort() throws IOException {
        App.setRoot("clients/clients");
    }

    @FXML
    public void initialize() {
        client.addListener((obs, oldClient, newClient) -> {
            if (newClient != null) {
                inputFirstName.setText(newClient.getFirstname());
                inputLastName.setText(newClient.getLastname());
                inputMail.setText(newClient.getEmail());
            }
        });
    }

    public EditClientController() {
    }

    public void setClient(Client client) {
        this.client.set(client);
    }
}