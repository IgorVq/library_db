package cda.bibliotheque.controller.Editors;

import java.io.IOException;
import cda.bibliotheque.App;
import cda.bibliotheque.dao.EditorDAO;
import cda.bibliotheque.modele.Editor;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.DatePicker;
import javafx.scene.control.TextField;

public class CreateEditorController {

    @FXML
    private DatePicker inputCreationDate;

    @FXML
    private TextField inputLabel;

    private final EditorDAO editorDAO = new EditorDAO();

    @FXML
    void submit(ActionEvent event) throws IOException {
        Editor editor = new Editor();
        editor.setCreationDate(inputCreationDate.getValue());
        editor.setLabel(inputLabel.getText());
        editorDAO.addEditor(editor);
        App.setRoot("editors/editors");
    }

    @FXML private void abort() throws IOException {
        App.setRoot("editors/editors");
    }

}