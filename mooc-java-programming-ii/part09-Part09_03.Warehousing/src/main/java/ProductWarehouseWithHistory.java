/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

/**
 *
 * @author jjt
 */
public class ProductWarehouseWithHistory extends ProductWarehouse{
    private ChangeHistory history;
    
    public ProductWarehouseWithHistory(String productName, double capacity, double initialBalance){
        super(productName, capacity);
        
        this.history = new ChangeHistory();
        this.history.add(initialBalance);
        
        super.addToWarehouse(initialBalance);
    }
    
    public String history(){
        return history.toString();
    }
    
    public void addToWarehouse(double amount){
      
        
       super.addToWarehouse(amount);
       history.add(super.getBalance());
    }
    
    public double takeFromWarehouse(double amount){
        double returnedValue =  super.takeFromWarehouse(amount);
        history.add(super.getBalance());
        return returnedValue;
    }
    
    public void printAnalysis(){
        System.out.println("Product: " + super.getName() + "\n" + "History: " + history.toString() + 
                "\n" + "Largest amount of product: " + history.maxValue() + "\n" + "Smallest amount of product: "
                        + history.minValue() + "\n" + "Average: " + history.average());
    }
    
    
    
}
