package gpacalc;

import java.util.Map;

public class Course {
    private static final Map<String, Double> GRADE_POINTS = Map.of(
            "A+", 4.5, "A0", 4.0, "B+", 3.5, "B0", 3.0,
            "C+", 2.5, "C0", 2.0, "D+", 1.5, "D0", 1.0, "F", 0.0);

    private final String type;
    private final String name;
    private final int credit;
    private final String grade;

    public Course(String type, String name, int credit, String grade) {
        validateName(name);
        validateCredit(credit);
        validateGrade(grade);
        this.type = type;
        this.name = name;
        this.credit = credit;
        this.grade = grade;
    }

    public static Course from(String type, String text) {
        String[] parts = text.split("-");
        if (parts.length != 3) {
            throw new IllegalArgumentException("과목명-학점-성적 형식으로 입력해야 합니다.");
        }
        int credit = Integer.parseInt(parts[1]);
        return new Course(type, parts[0], credit, parts[2]);
    }

    public String describe() {
        return "[" + type + "] " + name + "," + credit + "," + grade;
    }

    public int getCredit() {
        return credit;
    }

    public double getPoint() {
        return GRADE_POINTS.get(grade);
    }

    public boolean isPassFail() {
        return grade.equals("P") || grade.equals("NP");
    }

    public boolean isMajor() {
        return type.equals("전공");
    }

    public boolean isEarned() {
        return !grade.equals("F") && !grade.equals("NP");
    }

    // 예외 처리 (10자리 + 공백만으로 구성)
    private static void validateName(String name) {
        if (name.isBlank() || name.length() > 10 || name.isEmpty()) {
            throw new IllegalArgumentException("과목 명은 10자리 이내이며 공백만으로 구성되면 안됨.");

        }
    }

    // 예외 처리 (학점 1~4)
    private static void validateCredit(int credit) {
        if (credit < 1 || credit > 4) {
            throw new IllegalArgumentException("학점은 1점부터 4점까지 입력.");
        }
    }

    // 예외 처리 (성적 A+~F, P, NP)
    private static void validateGrade(String grade) {
        if (!GRADE_POINTS.containsKey(grade) && !grade.equals("P") && !grade.equals("NP")) {
            throw new IllegalArgumentException("성적은 A+~F, P, NP 중 하나여야 함.");
        }
    }
}