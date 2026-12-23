package gpacalc;

import java.util.ArrayList;

public class Calculator {
    private ArrayList<Course> courses;

    public Calculator(ArrayList<Course> courses) {
        this.courses = courses;
    }

    public int getEarnedCredit() {
        int total = 0;
        for (Course course : courses) {
            if (GradeTable.isEarned(course.getGrade())) {
                total += course.getCredit();
            }
        }
        return total;
    }

    public double getGpa() {
        return calculateAverage(false);
    }

    public double getMajorGpa() {
        return calculateAverage(true);
    }

    private double calculateAverage(boolean majorOnly) {
        double weightSum = 0;
        int creditSum = 0;

        for (Course course : courses) {
            if (majorOnly && !course.isMajor()) {
                continue;
            }
            if (GradeTable.isPassFail(course.getGrade())) {
                continue;
            }
            weightSum += GradeTable.getPoint(course.getGrade()) * course.getCredit();
            creditSum += course.getCredit();
        }

        if (creditSum == 0) {
            return 0.0;
        }
        return weightSum / creditSum;
    }
}