package gpacalc;

import java.util.List;
import java.util.ArrayList;
import java.util.Arrays;

import static camp.nextstep.edu.missionutils.Console.readLine;

import camp.nextstep.edu.missionutils.Console;

public class Application {
    public static void main(String[] args) {
        //TODO: 구현
        //전공 입력
        String majorInput = Console.readLine();
        List<Course> majorCourses = CourseParser.parse(majorInput, true);
        //교양 입력
        String liberalInput = Console.readLine();
        List<Course> liberalCourses = CourseParser.parse(liberalInput, false);

        //과목 목록 출력
        System.out.println("<과목 목록>");

        for (Course course : majorCourses) {
            System.out.println("[전공] " + course.getName() + ","
                    + course.getCredit() + "," + course.getGrade());
        }

        for (Course course : liberalCourses) {
            System.out.println("[교양] " + course.getName() + ","
                    + course.getCredit() + "," + course.getGrade());
        }


        // 전공과 교양 리스트 합치기
        List<Course> allCourses = new ArrayList<>();
        allCourses.addAll(majorCourses);
        allCourses.addAll(liberalCourses);

        // 계산 메서드 호출
        int totalCredit = GradeAvg.calculateCredits(allCourses);
        double average = GradeAvg.calculateAverage(allCourses);
        double majorAverage = GradeAvg.calculateAverage(majorCourses);

        // 계산 결과 출력
        System.out.println("\n<취득학점>");
        System.out.println(totalCredit + "학점");

        System.out.println("\n<평점평균>");
        System.out.printf("%.2f / 4.5%n", average);

        System.out.println("\n<전공 평점평균>");
        System.out.printf("%.2f / 4.5%n", majorAverage);
    }
}
