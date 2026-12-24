package gpacalc;

public class Course {

    private String Subject;
    private int Credit;
    String Grade;

    public String getSubject() {
        return Subject;
    }

    public void setSubject(String subject) {
        if (subject.length() > 10 || subject.isBlank()) {
            throw new IllegalArgumentException("잘못된 과목명입니다.");
        }

        this.Subject = subject;
    }


    public int getCredit() {
        return Credit;
    }

    public void setCredit(int credit) {
        if (credit < 1 || credit > 4) {
            throw new IllegalArgumentException("학점은 1~4 사이여야 합니다.");
        }

        this.Credit = credit;
    }


    public String getGrade() {
        return Grade;
    }

    public void setGrade(String grade) {
        if (grade.equals("A+") || grade.equals("A0") ||
                grade.equals("B+") || grade.equals("B0") ||
                grade.equals("C+") || grade.equals("C0") ||
                grade.equals("D+") || grade.equals("D0") ||
                grade.equals("F") || grade.equals("P") ||
                grade.equals("NP")) {

            this.Grade = grade;

        } else {
            throw new IllegalArgumentException("잘못된 성적입니다.");
        }
    }


    //취득 학점 계산 (F나 NP면 0으로 반환)
    public int calculateCreditForFandNP() {
        if (Grade.equals("F") || Grade.equals("NP")) {
            return 0;
        }

        return Credit;
    }


    //학점 계산식
    public double calculateGradePoint() {
        double grade = 0.0;

        if (Grade.equals("A+")) {
            grade = 4.5;
        } else if (Grade.equals("A0")) {
            grade = 4.0;
        } else if (Grade.equals("B+")) {
            grade = 3.5;
        } else if (Grade.equals("B0")) {
            grade = 3.0;
        } else if (Grade.equals("C+")) {
            grade = 2.5;
        } else if (Grade.equals("C0")) {
            grade = 2.0;
        } else if (Grade.equals("D+")) {
            grade = 1.5;
        } else if (Grade.equals("D0")) {
            grade = 1.0;
        } else if (Grade.equals("F")) {
            grade = 0.0;
        }

        return grade;
    }

    //평점평균 계산용 학점 반환 (P와 NP 제외)
    public int calculateCreditForGPA() {
        if (Grade.equals("P") || Grade.equals("NP")) {
            return 0;
        }

        return Credit;
    }

    //성적 가중치 계산
    public double calculateWeightedGrade() {
        return calculateGradePoint() * calculateCreditForGPA();
    }



}
