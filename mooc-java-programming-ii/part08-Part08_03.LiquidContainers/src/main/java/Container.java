/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

/**
 *
 * @author jjt
 */
public class Container {

    private int volume;

    public Container() {
        this.volume = 0;
    }

    public int getVolume() {
        return this.volume;
    }

    public int add(int amount) {
        if (amount >= 0) {
            volume += amount;

            //volume cannot exceed 100
            if (volume > 100) {
                volume = 100;
            }
            
        }
        return volume;
    }

    public int remove(int amount) {
        if (amount >= 0) {
            volume -= amount;
            if (volume < 0) {
                volume = 0;
            }
            
        }
        return volume;
    }
}
