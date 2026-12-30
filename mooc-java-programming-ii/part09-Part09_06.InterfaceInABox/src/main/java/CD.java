/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

/**
 *
 * @author jjt
 */
public class CD  implements Packable{
    private String artist ;
    private String cdName;
    private int publicationYear;
    private double cdWeight;
    
    public CD(String artist, String cdName, int publicationYear){
        this.artist = artist;
        this.cdName = cdName;
        this.publicationYear = publicationYear;
        this.cdWeight = 0.1;
    }
    
    @Override
    public double weight(){
        return cdWeight;
    }
    
    public String getArtist(){
        return this.artist;
    }
    
    public String getCdName(){
        return this.cdName;
    }
    
    public String toString(){
        return getArtist() + ": " + getCdName() + " (" + this.publicationYear + ")";
    }
    
    
}
