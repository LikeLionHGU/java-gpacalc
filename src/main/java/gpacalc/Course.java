package gpacalc;

public class Course {
    //과목명
    private String name;
    //과목학점
    private int credit;
    //과목성적
    private String grade;
    //교양 전공 성적 분리
    private boolean major;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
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

    public boolean isMajor() {
        return major;
    }

    public void setMajor(boolean major) {
        this.major = major;
    }





}
