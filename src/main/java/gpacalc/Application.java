package gpacalc;

import camp.nextstep.edu.missionutils.Console;
import java.util.List;
import java.util.ArrayList;

public class Application {
    public static void main(String[] args) {
        System.out.println("전공 과목명과 이수학점, 평점을 입력해주세요:");
        String majorInput=Console.readLine();
        String[] majorCourses = majorInput.split(",");
        System.out.println("교양 과목명과 이수학점, 평점을 입력해주세요:");
        String generalInput=Console.readLine();
        String[] generalCourses = generalInput.split(",");

        List<Course> majorList = new ArrayList<>();
        for (String course : majorCourses) {
            String[] parts = course.split("-");
            if (parts.length != 3) {
                throw new IllegalArgumentException("잘못된 입력입니다.");
            }
            String subjectName = parts[0];
            int credit = Integer.parseInt(parts[1]);
            String grade = parts[2];
            Course newCourse = new Course(subjectName, credit, grade);
            majorList.add(newCourse);
        }
        List<Course> generalList = new ArrayList<>();
        for (String course : generalCourses) {
            String[] parts = course.split("-");
            if (parts.length != 3) {
                throw new IllegalArgumentException("잘못된 입력입니다.");
            }
            String subjectName = parts[0];
            int credit = Integer.parseInt(parts[1]);
            String grade = parts[2];
            Course newCourse = new Course(subjectName, credit, grade);
            generalList.add(newCourse);
        }
        List<Course> allList = new ArrayList<>();
        allList.addAll(majorList);
        allList.addAll(generalList);

        Calculator calculator = new Calculator();
        double totalGPA = calculator.calculateGPA(allList);
        double majorGPA = calculator.calculateGPA(majorList);
        int earnedCredits = calculator.calculateEarnedCredits(allList);

        System.out.println("<과목 목록>");
        for (Course course : majorList) {
            System.out.println("[전공] " + course.getSubjectName()+","+course.getCredit()+","+course.getGrade());
        }
        for (Course course : generalList) {
            System.out.println("[교양] " + course.getSubjectName()+","+course.getCredit()+","+course.getGrade());
        }
        System.out.println("<취득학점>");
        System.out.println(earnedCredits + "학점");

        System.out.println("<평점평균>");
        System.out.println(totalGPA + " / 4.5");

        System.out.println("<전공 평점평균>");
        System.out.println(majorGPA + " / 4.5");
    }
}
