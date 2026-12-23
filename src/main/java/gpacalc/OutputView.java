package gpacalc;

import java.util.ArrayList;

public class OutputView {

    public static void printCourses(ArrayList<Course> courses) {
        System.out.println();
        System.out.println("<과목 목록>");
        for (Course course : courses) {
            System.out.println(course.getType() + " " + course.getName() + ","
                    + course.getCredit() + "," + course.getGrade());
        }
    }

    public static void printEarnedCredit(int credit) {
        System.out.println();
        System.out.println("<취득학점>");
        System.out.println(credit + "학점");
    }

    public static void printGpa(double gpa) {
        System.out.println();
        System.out.println("<평점평균>");
        System.out.println(String.format("%.2f", gpa) + " / 4.5");
    }

    public static void printMajorGpa(double gpa) {
        System.out.println();
        System.out.println("<전공 평점평균>");
        System.out.println(String.format("%.2f", gpa) + " / 4.5");
    }
}