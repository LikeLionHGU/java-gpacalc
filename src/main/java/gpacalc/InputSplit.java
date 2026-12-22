package gpacalc;

import java.util.ArrayList;
import java.util.List;

public class InputSplit {
    public List<Course> splitCourse(String line, boolean isMajor) {

        List<Course> courseList = new ArrayList<>();
        String[] courses = line.split(",", -1);

        for (String course : courses) {
            String[] fields = course.split("-", -1); //split the split courses by tgheir fields


            String courseName = fields[0];
            int courseCredit = Integer.parseInt(fields[1]);
            Grade courseGrade = Grade.from(fields[2]);
            Validation.validateCourseName(courseName);

            Validation.validateCourseCredit(courseCredit);
            Validation.validateCourseGrade(courseGrade.getName());


            if (isMajor) {
                courseList.add(new Major(courseName, courseCredit, courseGrade));
            } else {
                courseList.add(new Elective(courseName, courseCredit, courseGrade));
            }

        }

        return courseList;
    }



}
