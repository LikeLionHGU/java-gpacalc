package gpacalc;

import java.util.List;

public class GradeAvg {

    // 문자열 성적을 숫자 평점으로 변환
    public static double convertGrade(String grade) {
        return switch (grade) {
            case "A+" -> 4.5;
            case "A0" -> 4.0;
            case "B+" -> 3.5;
            case "B0" -> 3.0;
            case "C+" -> 2.5;
            case "C0" -> 2.0;
            case "D+" -> 1.5;
            case "D0" -> 1.0;
            case "F" -> 0.0;
            default -> throw new IllegalArgumentException();
        };
    }
    //평점평균 = 과목성적가중치의 총합 / 과목학점의 총합
    public static double calculateAverage(List<Course> courses) {
        double totalScore = 0;
        int totalCredit = 0;

        for (Course course : courses) {
            String grade = course.getGrade();

            if (grade.equals("P") || grade.equals("NP")) {
                continue;
            }
            //과목성적가중치 = 과목평점 * 과목학점
            totalScore += convertGrade(grade) * course.getCredit();
            totalCredit += course.getCredit();
        }

        if (totalCredit == 0) {
            return 0;
        }



        return totalScore / totalCredit;
    }

    //취득학점 계산 F랑 NP제외
    public static int calculateCredits(List<Course> courses) {
        int totalCredit = 0;

        for (Course course : courses) {
            String grade = course.getGrade();

            if (grade.equals("F") || grade.equals("NP")) {
                continue;
            }

            totalCredit += course.getCredit();
        }

        return totalCredit;
    }
}
