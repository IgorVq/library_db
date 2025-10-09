package cda.bibliotheque.controller.Editors;

import java.io.IOException;
import cda.bibliotheque.App;
import cda.bibliotheque.dao.EditorDAO;
import cda.bibliotheque.modele.Editor;
import javafx.beans.property.ObjectProperty;
import javafx.beans.property.SimpleObjectProperty;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.DatePicker;
import javafx.scene.control.TextField;

public class EditEditorController {
    private final ObjectProperty<Editor> editor = new SimpleObjectProperty<>();
    private final EditorDAO editorDAO = new EditorDAO();

    @FXML
    private DatePicker inputCreationDate;

    @FXML
    private TextField inputLabel;

    @FXML
    void submit(ActionEvent event) throws IOException {
        Editor newEditor = editor.get();
        newEditor.setCreationDate(inputCreationDate.getValue());
        newEditor.setLabel(inputLabel.getText());
        editorDAO.updateEditor(newEditor);
        App.setRoot("editors/editors");
    }

    @FXML private void abort() throws IOException {
        App.setRoot("editors/editors");
    }

    @FXML
    public void initialize() {
        editor.addListener((obs, oldEditor, newEditor) -> {
            if (newEditor != null) {
                inputLabel.setText(newEditor.getLabel());
                inputCreationDate.setValue(newEditor.getCreationDate());
            }
        });
    }

    public EditEditorController() {
    }

    public void setEditor(Editor editor) {
        this.editor.set(editor);
    }
}