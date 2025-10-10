package cda.bibliotheque.controller.Editors;

import java.io.IOException;
import java.time.LocalDate;

import cda.bibliotheque.App;
import cda.bibliotheque.dao.EditorDAO;
import cda.bibliotheque.modele.Editor;
import javafx.beans.property.SimpleObjectProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.control.Button;
import javafx.scene.control.TableCell;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.layout.HBox;

public class EditorController {
    @FXML
    private TableColumn<Editor, LocalDate> colCreationDate;

    @FXML
    private TableColumn<Editor, String> colLabel;

    @FXML
    private TableView<Editor> editorsTable;

    @FXML
    private TableColumn<Editor, Void> colActions;

    private final ObservableList<Editor> editorList = FXCollections.observableArrayList();
    private final EditorDAO editorDAO = new EditorDAO();

    @FXML
    public void initialize() {
        colLabel.setCellValueFactory(cell -> new SimpleStringProperty(cell.getValue().getLabel()));
        colCreationDate.setCellValueFactory(cell -> new SimpleObjectProperty<LocalDate>(cell.getValue().getCreationDate()));
        colActions.setCellFactory(cell -> new TableCell<>() {
            private final Button buttonEdit = new Button("Modifier");
            private final Button buttonDelete = new Button("Supprimer");
            private final HBox box = new HBox(10, buttonEdit, buttonDelete);
            {
                buttonEdit.setOnAction(event -> {
                    int index = getIndex();
                    Editor editorToEdit = getTableView().getItems().get(index);
                    try {
                        FXMLLoader loader = new FXMLLoader(App.class.getResource("editors/editEditor.fxml"));
                        Parent parent = loader.load();
                        EditEditorController editEditorController = loader.getController();
                        editEditorController.setEditor(editorToEdit);
                        App.getScene().setRoot(parent);
                    } catch (IOException e) {
                        System.err.println("Erreur lors du chargement de la vue d'édition : " + e.getMessage());
                    }
                });
                buttonDelete.setOnAction(event -> {
                    int index = getIndex();
                    Editor editorToDelete = editorsTable.getItems().get(index);
                    editorDAO.deleteEditor(editorToDelete.getId());
                    loadEditors();
                });
            }

            @Override
            protected void updateItem(Void item, boolean empty) {
                super.updateItem(item, empty);
                if (empty) {
                    setGraphic(null);
                } else {
                    setGraphic(box);
                }
            }
        });
        loadEditors();
    }

    private void loadEditors() {
        editorList.setAll(editorDAO.getAllEditors());
        editorsTable.setItems(editorList);
    }

    @FXML private void switchToCreate() throws IOException {
        App.setRoot("editors/createEditor");
    }

    @FXML private void switchToMenu() throws IOException {
        App.setRoot("primary");
    }
}
