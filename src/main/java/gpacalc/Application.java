package gpacalc;

import java.util.ArrayList;
import java.util.List;

public class Application {
    public static void main(String[] args) {
        List<Course> courses = new ArrayList<>();

//        System.out.println("전공 과목명과 이수학점, 평점을 입력해주세요(예시: 프로그래밍언어론-3-A+,소프트웨어공학-3-B+):");
//        String majorInput = Console.readLine();
        String majorInput = InputView.readMajorCourses();
        addCourses(courses, "전공", majorInput);

//        System.out.println("교양 과목명과 이수학점, 평점을 입력해주세요(예시: 선형대수학-3-C0,인간관계와자기성장-3-P):");
//        String electiveInput = Console.readLine();
        String electiveInput = InputView.readElectiveCourses();
        addCourses(courses, "교양", electiveInput);

        Courses allCourses = new Courses(courses);      //이 줄이 없으면 calculateEarnedCredits()를 부를 객체가 없음!! (매우 중요)

//        System.out.println("<과목 목록>");
//        for (Course course : courses) {
//            System.out.println(course.describe());
//        }
        OutputView.printCourses(courses);

//        System.out.println("<취득학점>");
//        System.out.println(calculateEarnedCredits(courses) + "학점");
//
//        System.out.println("<평점평균>");
//        System.out.println(String.format("%.2f", calculateGpa(courses)) + " / 4.5");
//
//        System.out.println("<전공 평점평균>");
//        System.out.println(String.format("%.2f", calculateGpa(filterMajor(courses))) + " / 4.5");
//        int earnedCredits = calculateEarnedCredits(courses);
        int earnedCredits = allCourses.calculateEarnedCredits();        //얘도 같이 바꿔야함 아래도
        OutputView.printEarnedCredits(earnedCredits);

//        double gpa = calculateGpa(courses);
        double gpa = allCourses.calculateGpa();
        OutputView.printGpa(gpa);

//        double majorGpa = calculateGpa(filterMajor(courses));
//        Courses majorCourses = new Courses(filterMajor(courses));
        Courses majorCourses = allCourses.filterMajor();
        double majorGpa = majorCourses.calculateGpa();
        OutputView.printMajorGpa(majorGpa);

    }

    private static void addCourses(List<Course> courses, String type, String input) {
        for (String text : input.split(",")) {
            courses.add(Course.from(type, text));
        }
    }


//    private static int calculateEarnedCredits(List<Course> courses) {
//        int sum = 0;
//        for (Course course : courses) {
//            if (course.isEarned()) {
//                sum += course.getCredit();
//            }
//        }
//        return sum;
//    }

//    private static double calculateGpa(List<Course> courses) {
//        double pointSum = 0;
//        int creditSum = 0;
//        for (Course course : courses) {
//            if (!course.isPassFail()) {
//                pointSum += course.getPoint() * course.getCredit();
//                creditSum += course.getCredit();
//            }
//        }
//        return pointSum / creditSum;
//    }

//    private static List<Course> filterMajor(List<Course> courses) {
//        List<Course> majors = new ArrayList<>();
//        for (Course course : courses) {
//            if (course.isMajor()) {
//                majors.add(course);
//            }
//        }
//        return majors;
//    }


}