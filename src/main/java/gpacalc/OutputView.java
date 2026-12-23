package gpacalc;

import java.util.List;

public class OutputView {
    public static void printCourses(List<Course> courses){      //매개변수. 부를때 넘겨받아서 courses로 넣음.
        System.out.println("<과목 목록>");
        for (Course course:courses){
            System.out.println(course.describe());
        }
    }

    public static void printEarnedCredits(int earnedCredits){
        System.out.println("<취득학점>");
        System.out.println(earnedCredits+"학점");
    }

    public static void printGpa(double gpa){
        System.out.println("<평점평균>");
        System.out.println(String.format("%.2f",gpa)+" / 4.5");
    }

    public static void printMajorGpa(double majorGpa){
        System.out.println("<전공 평점평균>");
        System.out.println(String.format("%.2f",majorGpa)+" / 4.5");
    }
}
