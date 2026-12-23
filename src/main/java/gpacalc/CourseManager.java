package gpacalc;

import java.awt.*;
import java.util.ArrayList;
import java.util.Scanner;

public class CourseManager implements GradeCalculater {
    Scanner sc = new Scanner(System.in);
    private ArrayList<Course> courseMList= new ArrayList<>();
    private ArrayList<Course> courseEList= new ArrayList<>();

    public void printCourse(){    //과목 목록 출력
        System.out.println("\n<과목 목록>");
        for(Course c : courseMList){
            System.out.printf("[전공] %s,%d,%s\n",c.getName(),c.getCredit(),c.getGrade());
        }
        for(Course c : courseEList){
            System.out.printf("[교양] %s,%d,%s\n",c.getName(),c.getCredit(),c.getGrade());
        }
        System.out.println();
    }

    private int totalCredit = 0;        //취득학점(F, NP 제외)
    private int totalGradeCredit = 0;   //평균계산 취득학점(P, NP 제외)
    private double sumMajorGrade = 0.0; //전공 학점 합계
    private double gradePoints = 0.0;   //과목성적가중치

    @Override
    public void creditCalculate(){
        for(Course c : courseMList){ // 전공일 때
            if(c.getGrade().equals("F")||c.getGrade().equals("NP")) continue;
            totalCredit += c.getCredit(); //취득 학점 계산
        }

        for(Course c : courseEList){ // 교양일 때
            if(c.getGrade().equals("F")||c.getGrade().equals("NP")) continue;
            totalCredit += c.getCredit(); //취득 학점 계산
        }

        System.out.println("<취득학점>\n"+totalCredit+"학점");
        System.out.println();
    }

    public void gradePointCalculate(){
        for(Course c : courseMList){ // 전공일 때
            if(c.getGrade().equals("P")||c.getGrade().equals("NP")) continue;
            totalGradeCredit += c.getCredit(); //과목 학점

            double grade = calculateGrade(c);//과목 평점 계산
            sumMajorGrade += grade; //전공 평점 합계

            gradePoints += grade * c.getCredit();//과목 성적 가중치(과목 평점 * 과목 학점) 계산

        }
        for(Course c : courseEList){ // 교양일 때
            if(c.getGrade().equals("P")||c.getGrade().equals("NP")) continue;
            totalGradeCredit += c.getCredit(); //과목 학점

            double grade = calculateGrade(c); //과목 평점 계산

            gradePoints += grade * c.getCredit();//과목 성적 가중치 계산
        }

        System.out.printf("<평점평균>\n%.2f / 4.5\n",gradePoints/totalGradeCredit); // 평점 평균 = 과목성적가중치의 총합 / 과목학점의 총합
        System.out.println();

        System.out.print("<전공 평점평균>\n"+sumMajorGrade/courseMList.size()+" / 4.5");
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
