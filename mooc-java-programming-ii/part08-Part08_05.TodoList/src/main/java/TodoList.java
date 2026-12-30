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
public class TodoList {

    private ArrayList<String> tasks;

    public TodoList() {
        this.tasks = new ArrayList<String>();

    }

    public void add(String task) {
        tasks.add(task);
    }

    public void print() {
        if (tasks.size() > 0) {
            for (int i = 0; i < tasks.size(); i++) {
                System.out.println(i + 1 + ": " + tasks.get(i));
            }
        }
        
    }

    public void remove(int number) {
        tasks.remove(number - 1);
    }
}
