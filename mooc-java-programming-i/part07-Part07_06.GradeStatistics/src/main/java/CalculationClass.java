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
public class CalculationClass {

    ArrayList<Integer> pointsArray;
    ArrayList<Integer> passedPointsArray;
    //userInterface userInterface;

    public CalculationClass() {
        this.pointsArray = new ArrayList<Integer>();
        this.passedPointsArray = new ArrayList<Integer>();
    }

    public void addPoint(int point) {
        this.pointsArray.add(point);
    }

    public void addPassed(int point) {
        this.passedPointsArray.add(point);
    }

    public ArrayList<Integer> getPoints() {
        return this.pointsArray;
    }

    public ArrayList<Integer> getPassedPoints() {
        return this.passedPointsArray;
    }

    public double pointAverage() {
        if (this.pointsArray.size() == 0) {
            return 0.0;
        } else {
            int count = 0;
            int sum = 0;

            for (int i = 0; i < this.pointsArray.size(); i++) {
                sum += this.pointsArray.get(i);
                count++;
            }

            double pointAverage = sum * 1.0 / count;
            return pointAverage;
        }

    }

    public double passedPointsAverage() {
        if (this.passedPointsArray.size() == 0) {
            return 0.0;
        } else {
            int count = 0;
            int sum = 0;

            for (int i = 0; i < this.passedPointsArray.size(); i++) {
                sum += this.passedPointsArray.get(i);
                count++;

            }

            double average = sum * 1.0 / count;
            return average;
        }
    }

    public double passPercentage() {
        if (this.pointsArray.size() == 0) {
            return 0.0;
        }
        double passPercentage = 100.0 * this.passedPointsArray.size() / this.pointsArray.size();
        return passPercentage;
    }

}
