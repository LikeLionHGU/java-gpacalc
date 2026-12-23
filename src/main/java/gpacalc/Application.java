package gpacalc;

import java.util.ArrayList;

public class Application {
    public static void main(String[] args) {
        ArrayList<Course> courses = new ArrayList<>();
        courses.addAll(InputView.readMajors());
        courses.addAll(InputView.readGenerals());

        Calculator calculator = new Calculator(courses);

        OutputView.printCourses(courses);
        OutputView.printEarnedCredit(calculator.getEarnedCredit());
        OutputView.printGpa(calculator.getGpa());
        OutputView.printMajorGpa(calculator.getMajorGpa());
    }
}