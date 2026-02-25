package org.example;

import java.util.ArrayList;
import java.util.List;
import javafx.application.Application;

public class Notebook {

        private List<Note> notes;

        public Notebook() {
            notes = new ArrayList<Note>();
        }

        public void addNote(Note note) {
            notes.add(note);
        }

        public List<Note> getNotes() {
            return notes;
        }
    }

