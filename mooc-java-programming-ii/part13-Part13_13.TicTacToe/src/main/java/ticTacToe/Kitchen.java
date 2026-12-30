/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package ticTacToe;

/**
 *
 * @author jjt
 */
public class Kitchen {
    private int count;
    
    public Kitchen(){
        this.count = 0;
    }
    
    
    public String XandOGenerator(){
        if(count%2 == 0){
            count++;
            return "X";
        }else{
            count++;
            return "O";
        }
       
    }
    
    
}
