package gpacalc;

public class Course {
    private String subjectName;
    private int credit;
    private String grade;

    public String getSubjectName() {
        return subjectName;
    }

    public void setSubjectName(String subjectName) {
        this.subjectName = subjectName;
    }

    public int getCredit() {
        return credit;
    }

    public void setCredit(int credit) {
        this.credit = credit;
    }

    public String getGrade() {
        return grade;
    }

    public void setGrade(String grade) {
        this.grade = grade;
    }

    public Course(String subjectName, int credit, String grade) {
        this.subjectName = subjectName;
        this.credit = credit;
        this.grade = grade;
        if (credit < 1 || credit > 4) {
            throw new IllegalArgumentException("잘못된 학점입니다.");
        }
        if (subjectName.length() > 10 || subjectName.isBlank()) {
            throw new IllegalArgumentException("잘못된 입력입니다.");
        }
        if (
                !grade.equals("A+") &&
                        !grade.equals("A0") &&
                        !grade.equals("B+") &&
                        !grade.equals("B0") &&
                        !grade.equals("C+") &&
                        !grade.equals("C0") &&
                        !grade.equals("D+") &&
                        !grade.equals("D0") &&
                        !grade.equals("F") &&
                        !grade.equals("P") &&
                        !grade.equals("NP")
        ) {
            throw new IllegalArgumentException("잘못된 성적입니다.");
        }

    }

}
