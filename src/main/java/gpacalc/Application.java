package gpacalc;

import java.util.ArrayList;
import java.util.List;

public class Application {
    public static void main(String[] args) {
        Input input = new Input();
        InputSplit inputSplit = new InputSplit();
        GPACalc gpacalc = new GPACalc();
        Output output = new Output();

        String majorLine = input.inputMajor();
        List<Course> majors = inputSplit.splitCourse(majorLine, true); //major so true

        String electiveLine = input.inputElectives();
        List<Course> electives = inputSplit.splitCourse(electiveLine, false);

        List<Course> allCourses = new ArrayList<>();
        allCourses.addAll(majors);
        allCourses.addAll(electives); // all in one arraylist

        output.printCourseList(majors,electives);
        output.printTotalCredit(gpacalc.totalCredit(allCourses));
        output.printGpa("평점평균", gpacalc.gpaTotal(allCourses) );
        output.printGpa("전공 평점평균", gpacalc.gpaTotal(majors) );
    }
}
