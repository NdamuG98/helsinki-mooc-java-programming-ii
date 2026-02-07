package application;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.HashMap;
import java.util.Random;

public class Dictionary   <K,V> {
    private List<String> wordList;
    private Map<String, String> dictionary;
    
    public Dictionary () {
        this.dictionary = new HashMap<>();
        this.wordList = new ArrayList<>();     
        add("sana", "word");
    }
    
    public void add(String word, String translation) {
        if (this.wordList.contains(word))   {
            return;
        }
        this.wordList.add(word);
        this.dictionary.put(word, translation);
    }
    
    public String get(String word) {
        return this.dictionary.get(word);
    }
    
    public String getRandomWord() {
        Random random = new Random();
        return this.wordList.get(random.nextInt(this.wordList.size()));
    }
}
