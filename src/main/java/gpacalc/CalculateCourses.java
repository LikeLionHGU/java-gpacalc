package gpacalc;

import java.util.ArrayList;

public class CalculateCourses implements GradeCalculater {
    private ArrayList<Course> ListMajor;
    private ArrayList<Course> ListElective;

    public CalculateCourses(AddCourses addCourses) {
        this.ListMajor = addCourses.getCourseMList();
        this.ListElective = addCourses.getCourseEList();
    }

    private int totalCredit = 0;
    private int totalGradeCredit = 0;
    private double sumMajorGrade = 0.0;
    private double gradePoints = 0.0;

    @Override
    public void creditCalculate(){
        for(Course c : ListMajor){ // 전공일 때
            if(c.getGrade().equals("F")||c.getGrade().equals("NP")) continue;
            totalCredit += c.getCredit(); //취득 학점 계산
        }

        for(Course c : ListElective){ // 교양일 때
            if(c.getGrade().equals("F")||c.getGrade().equals("NP")) continue;
            totalCredit += c.getCredit(); //취득 학점 계산
        }

        PrintCourses.printCredit(totalCredit);
    }

    public void gradePointCalculate(){
        for(Course c : ListMajor){ // 전공일 때
            if(c.getGrade().equals("P")||c.getGrade().equals("NP")) continue;
            totalGradeCredit += c.getCredit(); //과목 학점

            double grade = calculateGrade(c);//과목 평점 계산
            sumMajorGrade += grade; //전공 평점 합계

            gradePoints += grade * c.getCredit();//과목 성적 가중치(과목 평점 * 과목 학점) 계산

        }
        for(Course c : ListElective){ // 교양일 때
            if(c.getGrade().equals("P")||c.getGrade().equals("NP")) continue;
            totalGradeCredit += c.getCredit(); //과목 학점

            double grade = calculateGrade(c); //과목 평점 계산

            gradePoints += grade * c.getCredit();//과목 성적 가중치 계산
        }

        PrintCourses.printGradePoint(gradePoints,totalGradeCredit);
        PrintCourses.printMajorGrade(sumMajorGrade,ListMajor.size());
    }

    public double calculateGrade(Course c){
        if(c.getGrade().equals("P")||c.getGrade().equals("NP")){
            return 0.0;
        }
        double grade = 0.0;
        switch (c.getGrade()){
            case "A+": grade = 4.5; break;
            case "A0": grade = 4; break;
            case "B+": grade = 3.5; break;
            case "B0": grade = 3; break;
            case "C+": grade = 2.5; break;
            case "C0": grade = 2; break;
            case "D+": grade = 1.5; break;
            case "D0": grade = 1.0; break;
            case "F": grade = 0; break;
            default:
                throw new IllegalArgumentException();
        }
        return grade;
    }

}
