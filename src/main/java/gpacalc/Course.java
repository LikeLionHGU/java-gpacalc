package gpacalc;

public class Course {
    private String name;
    private int credit;
    private String grade;

    public Course(String name, int credit, String grade) {
        this.name = name;
        this.credit = credit;
        this.grade = grade;
    }

    public String getName() { return name; }
    public int getCredit() { return credit; }
    public String getGrade() { return grade; }
}
