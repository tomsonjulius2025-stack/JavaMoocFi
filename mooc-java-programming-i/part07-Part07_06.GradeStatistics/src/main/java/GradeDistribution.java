/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
import java.util.ArrayList;
import java.util.Collections;

/**
 *
 * @author jjt
 */
public class GradeDistribution {

    private ArrayList<Integer> points;
    private ArrayList<Integer> grades;

    public GradeDistribution() {
        this.points = new ArrayList<Integer>();
        this.grades = new ArrayList<Integer>();

    }

    public String printStar(int star) {
        int count = 0;
        String stars = "";
        if (star == 0) {
            return "";
        }

        while (count < star) {
            stars += "*";
            count++;
        }
        return stars;
    }

    public ArrayList<Integer> grade(ArrayList<Integer> points) {
        ArrayList<Integer> localGrades = new ArrayList<>();
        for (int i = 0; i < points.size(); i++) {
            if (points.get(i) < 50) {
                localGrades.add(0);
            } else if (points.get(i) < 60) {
                localGrades.add(1);
            } else if (points.get(i) < 70) {
                localGrades.add(2);
            } else if (points.get(i) < 80) {
                localGrades.add(3);
            } else if (points.get(i) < 90) {
                localGrades.add(4);
            } else {
                localGrades.add(5);
            }
        }
        return localGrades;
    }

    public void gradeDistributer(ArrayList<Integer> pointsArray) {
        ArrayList<Integer> gradess = grade(pointsArray);
        int desired = 5;
        int desiredCount = 0;
        while (desired >= 0) {

            for (int i = 0; i < gradess.size(); i++) {
                if (gradess.get(i) == desired) {
                    desiredCount++;
                } else {
                    continue;

                }

            }

            System.out.println(desired + ": " + printStar(desiredCount));

            desired--;
            desiredCount = 0;
        }

    }
}
