/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package dictionary;
import java.util.ArrayList;
import java.io.PrintWriter;
import java.nio.file.Paths;
import java.util.Scanner;
/**
 *
 * @author jjt
 */
public class SaveableDictionary {
   private ArrayList<String> entityArrayList;
   private String file;
   
   public SaveableDictionary(String file){
       this.file = file;
       this.entityArrayList = new ArrayList<>();
       
   }
    
    public SaveableDictionary(){
       this("file");
    }
    
    public void add(String word, String translation){
        entityArrayList.add(word + ":" + translation);
    }
    
    public String translate (String word ){
        String translation = entityArrayList.stream()
                .map(e -> e.split(":"))
                .filter(a -> a[0].equals(word)||a[1].equals(word))
                .map(p -> p[0].equals(word)?p[1]:p[0])
                .findFirst()
                .orElse(null);
          return translation;     
               
    }
    
    public void delete(String word){
      for (int i =0; i < entityArrayList.size(); i++){
          String[] tempoArray = entityArrayList.get(i).split(":");
          if(tempoArray[0].equals(word)|| tempoArray[1].equals(word)){
              entityArrayList.remove(entityArrayList.get(i));
          }
      }
    }
    
    public boolean load(){
        try(Scanner reader = new Scanner(Paths.get(file))){
            while(reader.hasNextLine()){
                String line = reader.nextLine();
                entityArrayList.add(line);
            }
            return true;
            
        }catch(Exception e){
          return false;  
        }
    }
    
    public boolean save(){
        try{
            PrintWriter writer = new PrintWriter(file);
            for (int i = 0; i < entityArrayList.size(); i++){
                writer.println(entityArrayList.get(i));
            }
            writer.close();
            return true;
        
        
        }catch(Exception e){
            return false;
        }
    }
}
