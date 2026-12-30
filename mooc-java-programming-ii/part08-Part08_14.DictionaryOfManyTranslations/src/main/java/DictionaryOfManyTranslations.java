/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
import java.util.ArrayList;
import java.util.HashMap;

/**
 *
 * @author jjt
 */
public class DictionaryOfManyTranslations {

    private HashMap< String, ArrayList<String>> dictionary;
    private ArrayList <String> arrayList;

    public DictionaryOfManyTranslations() {

        this.dictionary = new HashMap<>();
        this.arrayList = new ArrayList<>();
    }

    public void add(String word, String translation) {
        if (dictionary.containsKey(word)) {
            dictionary.get(word).add(translation);
        } else {
           ArrayList <String> aray = new ArrayList<>();
           aray.add(translation);
            dictionary.put(word, aray);
        }
    }

    public ArrayList<String> translate(String word) {
        if (this.dictionary.get(word) == null) {
            return new ArrayList<>();
        }
        return this.dictionary.get(word);
    }

    public void remove(String word) {
        if (dictionary.containsKey(word)) {
            
            dictionary.remove(word);
        }
    }
}
