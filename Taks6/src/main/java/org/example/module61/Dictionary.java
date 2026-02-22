package org.example.module61;

import java.util.HashMap;
import java.util.Map;

public class Dictionary {
    private final Map<String, String> dictionary;

    public Dictionary() {
        dictionary = new HashMap<>();
    }

    public synchronized void addWord(String word, String definition) {
        dictionary.put(word, definition);
        System.out.println(Thread.currentThread().getName() + " added entry: " + word);
    }

    public synchronized void removeWord(String word) {
        if (dictionary.remove(word) != null) {
            System.out.println(Thread.currentThread().getName() + " removed entry: " + word);
        } else {
            System.out.println(Thread.currentThread().getName() + " could not remove entry: " + word);
        }
    }

    public synchronized String getDefinition(String word) {
        return dictionary.get(word);
    }

    public synchronized int size() {
        return dictionary.size();
    }
}
