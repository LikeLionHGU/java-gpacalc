package gpacalc;

public class Course {
    private String name;
    private int credit;
    private String grade;

    public Course(String name, int credit, String grade) {
        if (name.length() > 10 || name.isBlank()) {
            throw new IllegalArgumentException("잘못된 과목명 입력");
        }
        if (credit < 1 || credit > 4) {
            throw new IllegalArgumentException("잘못된 학점 입력");
        }
        GradeTable.getPoint(grade);

        this.name = name;
        this.credit = credit;
        this.grade = grade;
    }

    public String getName() {
        return name;
    }

    public int getCredit() {
        return credit;
    }

    public String getGrade() {
        return grade;
    }

    public String getType() {
        return "";
    }

    public boolean isMajor() {
        return false;
    }
}