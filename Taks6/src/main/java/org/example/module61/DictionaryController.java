package org.example.module61;

public class DictionaryController {
    private final Dictionary dictionary;

    public DictionaryController(Dictionary dictionary) {
        this.dictionary = dictionary;
    }
    public String search(String word) {
        return dictionary.getDefinition(word);
    }
}
