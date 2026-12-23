package gpacalc;

import java.util.List;
import java.util.ArrayList;

public class Courses {
    private final List<Course> courses;     //못건들게 private + 실수 방지 final(해도 되고 안해도 됨..아마)

    public Courses(List<Course> courses){
        this.courses = courses;
    }

    public int calculateEarnedCredits(){
        int earnedCredits = 0;      //변수 이름 좀 더 쉽게 바꿈 (굳이)
        for (Course course : courses){
            if (course.isEarned()){
                earnedCredits += course.getCredit();
            }
        }
        return earnedCredits;
    }

    public double calculateGpa(){
        double totalPoints = 0;     //변수 이름 좀 더 쉽게 바꿈 (굳이)
        int totalCredits = 0;      //변수 이름 좀 더 쉽게 바꿈 (굳이)
        for (Course course : courses){
            if (!course.isPassFail()){
                totalPoints += course.getPoint() * course.getCredit();
                totalCredits += course.getCredit();
            }
        }
        return totalPoints / totalCredits;
    }

    public Courses filterMajor(){
        List<Course> majors = new ArrayList<>();
        for (Course course : courses){
            if (course.isMajor()){
                majors.add(course);
            }
        }
        return new Courses(majors);
    }
}
