package gpacalc;

import java.util.Scanner;

public class Application {
    public static void main(String[] args) {
        //TODO: 구현
        Scanner sc = new Scanner(System.in);
        AddCourses addCourses= new AddCourses();
        PrintCourses printCourses = new PrintCourses(addCourses);
        CalculateCourses calculateCourses = new CalculateCourses(addCourses);

        System.out.println("전공 과목명과 이수학점, 평점을 입력해주세요(예시: 프로그래밍언어론-3-A+,소프트웨어공학-3-B+):");
        String inputMajor = sc.nextLine();
        addCourses.addM(inputMajor);

        System.out.println("\n교양 과목명과 이수학점, 평점을 입력해주세요(예시: 선형대수학-3-C0,인간관계와자기성장-3-P):");
        String inputGenEd = sc.nextLine();
        addCourses.addE(inputGenEd);

        printCourses.printCourse();
        calculateCourses.creditCalculate(); //이수학점 계산
        calculateCourses.gradePointCalculate(); //평점 평균 계산
    }
}
