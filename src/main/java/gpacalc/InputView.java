package gpacalc;

import camp.nextstep.edu.missionutils.Console;
import java.util.ArrayList;

public class InputView {

    public static ArrayList<Course> readMajors() {
        System.out.println("전공 과목명과 이수학점, 평점을 입력해주세요(예시: 프로그래밍언어론-3-A+,소프트웨어공학-3-B+):");
        String input = Console.readLine();

        ArrayList<Course> courses = new ArrayList<>();
        for (String item : input.split(",")) {
            String[] parts = splitCourse(item);
            courses.add(new Major(parts[0], Integer.parseInt(parts[1]), parts[2]));
        }
        return courses;
    }

    public static ArrayList<Course> readGenerals() {
        System.out.println();
        System.out.println("교양 과목명과 이수학점, 평점을 입력해주세요(예시: 선형대수학-3-C0,인간관계와자기성장-3-P):");
        String input = Console.readLine();

        ArrayList<Course> courses = new ArrayList<>();
        for (String item : input.split(",")) {
            String[] parts = splitCourse(item);
            courses.add(new General(parts[0], Integer.parseInt(parts[1]), parts[2]));
        }
        return courses;
    }

    private static String[] splitCourse(String item) {
        String[] parts = item.split("-");
        if (parts.length != 3) {
            throw new IllegalArgumentException("잘못된 입력 형식");
        }
        return parts;
    }
}