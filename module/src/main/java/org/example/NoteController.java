package org.example;

import javafx.fxml.FXML;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;

import javafx.stage.Stage;


public class NoteController {

    @FXML
    private TextField titleField;

    @FXML
    private TextArea noteArea;

    @FXML
    private TextArea displayArea;

    private Notebook notebook = new Notebook();

    @FXML
    private void handleAddNote() {

        String title = titleField.getText();
        String content = noteArea.getText();

        if (title.isEmpty() || content.isEmpty()) {
            return;
        }

        Note note = new Note(title, content);
        notebook.addNote(note);

        updateDisplay();

        titleField.clear();
        noteArea.clear();
    }

    private void updateDisplay() {
        StringBuilder sb = new StringBuilder();
        for (Note note : notebook.getNotes()) {
            sb.append(note.toString());
        }
        displayArea.setText(sb.toString());
    }

}