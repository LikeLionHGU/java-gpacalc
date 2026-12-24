package gpacalc;

import java.util.List;
import java.util.ArrayList;

public class CourseParser {

    public static List<Course> parse (String input, boolean major){
        List<Course> courses = new ArrayList<>();
        //","기준으로 나누기
        String[] subjects = input.split(",");
        //배열의 반복문을 통해 "-" 기준으로 나누기
        for (String subject : subjects){
            String[] info = subject.split("-",-1);
            // 입력 형식 검사
            if (info.length != 3) {
                throw new IllegalArgumentException();
            }

            // 과목명 검사
            if (info[0].length() > 10 || info[0].isBlank()) {
                throw new IllegalArgumentException();
            }
            // 과목학점 검사
            int credit = Integer.parseInt(info[1]);

            if (credit < 1 || credit > 4) {
                throw new IllegalArgumentException();
            }
            // 과목성적 검사
            List<String> validGrades = List.of(
                    "A+", "A0", "B+", "B0", "C+", "C0",
                    "D+", "D0", "F", "P", "NP"
            );

            if (!validGrades.contains(info[2])) {
                throw new IllegalArgumentException();
            }


            Course course = new Course();

            course.setName(info[0]);
            course.setCredit(credit);
            course.setGrade(info[2]);
            course.setMajor(major);

            courses.add(course);
        }



        return courses;
    }


}
