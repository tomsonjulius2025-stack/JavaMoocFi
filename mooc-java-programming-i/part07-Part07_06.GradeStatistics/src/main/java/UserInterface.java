
import java.util.Scanner;

/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
/**
 *
 * @author jjt
 */
public class UserInterface {

    private Scanner scanner;
    private CalculationClass calculator;
    private GradeDistribution distributor;

    public UserInterface(Scanner scanner) {
        this.scanner = scanner;
        this.calculator = new CalculationClass();
        this.distributor = new GradeDistribution();

    }

    public void start() {
        System.out.println("Enter points totals,-1 stops:");
        while (true) {
            String pointTotals = scanner.nextLine();
            int intPointTotals = Integer.valueOf(pointTotals);

            if (intPointTotals == -1) {
                break;
            }
            if (intPointTotals < 0) {
                continue;
            }
            if (intPointTotals > 100) {
                continue;
            }
            if (intPointTotals >= 50) {
                this.calculator.addPassed(intPointTotals);
            }
            this.calculator.addPoint(intPointTotals);

        }

        //point average;
        System.out.println("Point average (all): " + this.calculator.pointAverage());

        //passed PointAverage;
        double passedPointAverage = this.calculator.passedPointsAverage();

        System.out.println("Point average (passing): " + passedPointAverage);

        //pass Percentage;
        double passPercentage = this.calculator.passPercentage();

        System.out.println("Pass percentage: " + passPercentage);

        //grading
        System.out.println("Grade distribution:");
        this.distributor.gradeDistributer(this.calculator.getPoints());

    }

}
