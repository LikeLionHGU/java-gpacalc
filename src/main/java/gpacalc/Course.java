package gpacalc;

public class Course {
    private String courseName;
    private int courseCredit;
    private Grade courseGrade;
    public Course(String courseName, int courseCredit, Grade courseGrade) {
        this.courseName = courseName;
        this.courseCredit = courseCredit;
        this.courseGrade = courseGrade;
    }

    public String getCourseName() {
        return courseName;
    }

    public void setCourseName(String courseName) {
        this.courseName = courseName;
    }

    public int getCourseCredit() {
        return courseCredit;
    }

    public void setCourseCredit(int courseCredit) {
        this.courseCredit = courseCredit;
    }

    public Grade getCourseGrade() {
        return courseGrade;
    }

    public void setCourseGrade(Grade courseGrade) {
        this.courseGrade = courseGrade;
    }
}
