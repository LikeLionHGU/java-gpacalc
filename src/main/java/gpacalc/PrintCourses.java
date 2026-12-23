package gpacalc;

import java.util.ArrayList;

public class PrintCourses {
    private ArrayList<Course> ListMajor;
    private ArrayList<Course> ListElective;

    public PrintCourses(AddCourses addCourses){
        this.ListElective = addCourses.getCourseEList();
        this.ListMajor = addCourses.getCourseMList();
    }

    public void printCourse(){    //과목 목록 출력
        System.out.println("\n<과목 목록>");
        for(Course c : ListMajor){
            System.out.printf("[전공] %s,%d,%s\n",c.getName(),c.getCredit(),c.getGrade());
        }
        for(Course c : ListElective){
            System.out.printf("[교양] %s,%d,%s\n",c.getName(),c.getCredit(),c.getGrade());
        }
        System.out.println();
    }

    public static void printCredit(int totalCredit){
        System.out.println("<취득학점>\n"+totalCredit+"학점");
        System.out.println();
    }

    public static void printGradePoint(double gradePoints,int totalGradeCredit){
        System.out.printf("<평점평균>\n%.2f / 4.5\n",gradePoints/totalGradeCredit); // 평점 평균 = 과목성적가중치의 총합 / 과목학점의 총합
        System.out.println();
    }

    public static void printMajorGrade(double sumMajorGrade, int size){
        System.out.print("<전공 평점평균>\n"+sumMajorGrade/size+" / 4.5");
    }




}
