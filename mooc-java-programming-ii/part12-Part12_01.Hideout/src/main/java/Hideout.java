/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
import java.util.ArrayList;

/**
 *
 * @author jjt
 */
public class Hideout<T> {

    private ArrayList<T> hidded;

    public Hideout() {
        this.hidded = new ArrayList<>();
    }

    public void putInHideout(T toHide) {
        if (hidded.size() == 0) {
            hidded.add(toHide);
        } else if (hidded.size() == 1) {
            hidded.add(toHide);
            hidded.remove(hidded.get(0));
        }

    }

    public T takeFromHideout() {
        if (hidded.size() != 0) {
            T taken = hidded.get(0);
            hidded.remove(hidded.get(0));
            return taken;
        }
        return null;

    }

    public boolean isInHideout() {
        if (hidded.size() != 0) {
            return true;
        }
        return false;
    }
}
