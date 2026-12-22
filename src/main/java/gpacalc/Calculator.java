package gpacalc;

import java.util.List;

public class Calculator {

    public double convertGrade(String grade) {
        double point = 0;
        if (grade.equals("A+")) {
            point = 4.5;
        } else if (grade.equals("A0")) {
            point = 4.0;
        } else if (grade.equals("B+")) {
            point = 3.5;
        } else if (grade.equals("B0")) {
            point = 3.0;
        } else if (grade.equals("C+")) {
            point = 2.5;
        } else if (grade.equals("C0")) {
            point = 2.0;
        } else if (grade.equals("D+")) {
            point = 1.5;
        } else if (grade.equals("D0")) {
            point = 1.0;
        } else if (grade.equals("F")) {
            point = 0;
        }
        return point;
    }
    public double calculateGPA(List<Course> courses) {
        double totalPoints = 0;
        int totalCredits = 0;
        for(Course course:courses){
            String grade = course.getGrade();
            if(!grade.equals("P") && !grade.equals("NP")) {
                double point = convertGrade(grade);
                int credit = course.getCredit();
                totalPoints += point * credit;
                totalCredits += credit;
            }
        }
        return Math.round((totalPoints / totalCredits)*100)/100.0;
    }
    public int calculateEarnedCredits(List<Course> courses) {
        int totalCredits = 0;
        for (Course course : courses) {
            String grade = course.getGrade();
            if(!grade.equals("F") && !grade.equals("NP")){
                totalCredits += course.getCredit();
            }
        }
        return totalCredits;
    }
}
