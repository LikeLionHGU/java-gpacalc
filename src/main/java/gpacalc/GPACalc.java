package gpacalc;

import java.util.List;

public class GPACalc {
    //total credit
    //GPA in general
    //Major GPA

    public int totalCredit(List<Course> courses) {
        int total = 0 ;
        for (Course course : courses) {
            if (course.getCourseGrade().earnsCredit()) {
                total += course.getCourseCredit();
            }
        }
        return total;
    }

    public double gpaTotal (List<Course> courses) {
       int totalCredit = 0 ;
       double totalGpa = 0;
       for (Course course : courses) {
           if(course.getCourseGrade().getName().equals("NP") || course.getCourseGrade().getName().equals("P") ){
               continue;
           }
           totalCredit += course.getCourseCredit();
           totalGpa += course.getCourseGrade().getGrade() * course.getCourseCredit();

       }
        if (totalCredit == 0) {
            return 0;
        }
       return totalGpa / totalCredit;
    }



}
