
package dictionary;

import java.util.HashMap;
import java.util.Scanner;
import java.nio.file.Paths;
import java.io.PrintWriter;

public class SaveableDictionary {
    private HashMap<String, String> dictionaryF;
    private HashMap<String, String> dictionaryR;
    private String dictionaryFile;
    
    public SaveableDictionary() {
        this.dictionaryF = new HashMap<>();
        this.dictionaryR = new HashMap<>();
    }
    
    public SaveableDictionary(String file) {
        this();
        this.dictionaryFile = file;
    }
    
    public boolean load() {
        try (Scanner file = new Scanner(Paths.get(this.dictionaryFile))) {
            while (file.hasNextLine()) {
                String line = file.nextLine();
                String[] parts = line.split(":");
                this.dictionaryF.put(parts[0], parts[1]);
                this.dictionaryR.put(parts[1], parts[0]);
            }
                    
        } catch (Exception e) {
            System.out.println("Message: " + e.getMessage());
            return false;
        }
        return true;
    }
    
    public boolean save() {
        
        try (PrintWriter writer = new PrintWriter(this.dictionaryFile)) {
            for (String word: this.dictionaryF.keySet()) {
                writer.println(word + ":" + this.dictionaryF.get(word));
            }
            writer.close();
            
        } catch (Exception e) {
            System.out.println("Message: " + e.getMessage());
            return false;
        }
        return true;
    }
    
    public void add(String word, String translation) {
        if (this.dictionaryF.containsKey(word)) {
            return;
        } else {
            this.dictionaryF.put(word, translation);
        }
        
        if (this.dictionaryR.containsKey(translation)) {
            return;
        } else {
            this.dictionaryR.put(translation, word);
        }
        
    }
    
    public String translate(String wordToTranslate) {
        return (this.dictionaryF.get(wordToTranslate) != null?
                this.dictionaryF.get(wordToTranslate) : 
                this.dictionaryR.get(wordToTranslate));
    }
    
    public void delete(String wordToDelete) {
        if (this.dictionaryF.containsKey(wordToDelete)) {
            String value = this.dictionaryF.remove(wordToDelete);
            this.dictionaryR.remove(value);
        }
        else if (dictionaryR.containsKey(wordToDelete)) {
            String value = this.dictionaryR.remove(wordToDelete);
            this.dictionaryF.remove(value);
        }
    }

}
