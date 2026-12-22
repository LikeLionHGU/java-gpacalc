package gpacalc;
import java.util.List;
public class Output {



    private void printCourses(String label, List<Course> courses) {
        for (Course course : courses) {
            System.out.println("[" + label + "] " + course.getCourseName() + "," + course.getCourseCredit() + ","
                    + course.getCourseGrade().getName());
        }
    }

    public void printCourseList(List<Course> majors, List<Course> electives) {
        System.out.println();
        System.out.println("<과목 목록>");
        printCourses("전공", majors);
        printCourses("교양", electives);
    }

    public void printTotalCredit(int totalCredit) {
        System.out.println();
        System.out.println("<취득학점>");
        System.out.println(totalCredit + "학점");
    }

    public void printGpa(String title, double gpa) {
        System.out.println();
        System.out.println("<" + title + ">");
        System.out.println(String.format("%.2f", gpa) + " / 4.5");
    }
}
