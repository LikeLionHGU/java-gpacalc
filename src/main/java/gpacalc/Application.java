package gpacalc;


import java.util.Scanner;

public class Application {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("전공 과목명과 이수학점, 평점을 입력해주세요(예시: 프로그래밍언어론-3-A+,소프트웨어공학-3-B+):");


        //전공 과목 배열에 담기
        String majorSubjectsList = sc.nextLine();

        String[] majorSubjects = majorSubjectsList.split(",");

        Major[] majorsCourses = new Major[majorSubjects.length];

        for (int i = 0; i < majorSubjects.length; i++) {
            String[] majorSubjectCreditGrade = majorSubjects[i].split("-");

            Major major = new Major();

            major.setSubject(majorSubjectCreditGrade[0]);
            major.setCredit(Integer.parseInt(majorSubjectCreditGrade[1]));
            major.setGrade(majorSubjectCreditGrade[2]);

            majorsCourses[i] = major;
        }


        System.out.println("교양 과목명과 이수학점, 평점을 입력해주세요(예시: 선형대수학-3-C0,인간관계와자기성장-3-P):");


        //교양 과목 배열에 담기
        String generalSubjectsList = sc.nextLine();

        String[] generalSubjects = generalSubjectsList.split(",");

        General[] generalCourses = new General[generalSubjects.length];

        for (int i = 0; i < generalSubjects.length; i++) {
            String[] generalSubjectCreditGrade = generalSubjects[i].split("-");

            General general = new General();

            general.setSubject(generalSubjectCreditGrade[0]);
            general.setCredit(Integer.parseInt(generalSubjectCreditGrade[1]));
            general.setGrade(generalSubjectCreditGrade[2]);

            generalCourses[i] = general;
        }

        //과목 목록 출력하기
        System.out.println("\n<과목 목록>");

        for (int i = 0; i < majorsCourses.length; i++) {
            System.out.println(
                    "[전공] " + majorsCourses[i].getSubject() + "," + majorsCourses[i].getCredit() + "," + majorsCourses[i].getGrade()
            );
        }

        for (int i = 0; i < generalCourses.length; i++) {
            System.out.println(
                    "[교양] " + generalCourses[i].getSubject() + "," + generalCourses[i].getCredit() + "," + generalCourses[i].getGrade()
            );
        }


        //취득 학점 계산하기
        int allCredit = 0;

        //전공 취득 학점 모두 더하기
        for (int i = 0; i < majorsCourses.length; i++) {
            allCredit += majorsCourses[i].calculateCreditForFandNP();
        }

        //추가로 교양 취득 학점 더하기
        for (int i = 0; i < generalCourses.length; i++) {
            allCredit += generalCourses[i].calculateCreditForFandNP();
        }

        System.out.println("\n<취득학점>");
        System.out.println(allCredit + "학점");

        
        //전공 학점 계산
        double majorTotalGrade = 0.0;
        int majorTotalCredit = 0;

        for (int i = 0; i < majorsCourses.length; i++) {
            majorTotalGrade += majorsCourses[i].calculateWeightedGrade();
            majorTotalCredit += majorsCourses[i].calculateCreditForGPA();
        }

        //교양 학점 계산
        double generalTotalGrade = 0.0;
        int generalTotalCredit = 0;

        for (int i = 0; i < generalCourses.length; i++) {
            generalTotalGrade += generalCourses[i].calculateWeightedGrade();
            generalTotalCredit += generalCourses[i].calculateCreditForGPA();
        }

        //전체 학점, 전공 학점 계산
        double average = (majorTotalGrade + generalTotalGrade) / (majorTotalCredit + generalTotalCredit);

        double majorAverage = majorTotalGrade / majorTotalCredit;

        System.out.println("\n<평점평균>");
        System.out.printf("%.2f / 4.5\n", average);

        System.out.println("\n<전공 평점평균>");
        System.out.printf("%.2f / 4.5\n", majorAverage);

    }
}





/*

            System.out.println("교양 과목명과 이수학점, 평점을 입력해주세요(예시: 선형대수학-3-C0,인간관계와자기성장-3-P):");

        String general = sc.nextLine();

        String[] generalSubjects = major.split(",");



        System.out.println("<과목 목록>");

        for (int i = 0; i < generalSubjects.length; i++) {
            String[] majorSubjectCreditGrade = generalSubjects[i].split("-");


            System.out.printf("%s,%s,%s\n", majorSubjectCreditGrade[0], majorSubjectCreditGrade[1],majorSubjectCreditGrade[2]);
        }


        System.out.println("<취득 학점>");

        for (int i = 0; i < generalSubjects.length; i++) {
            String[] majorSubjectCreditGrade = generalSubjects[i].split("-");

            allCredit += Integer.parseInt(majorSubjectCreditGrade[1]);

        }
        System.out.printf("%d학점\n", allCredit);

        double totalGrade = 0.0;
        int subjectCount = 0;

        for (int i = 0; i < generalSubjects.length; i++) {
            String[] majorSubjectCreditGrade = generalSubjects[i].split("-");

            double grade = 0.0;

            if (majorSubjectCreditGrade[2].equals("A+")) {
                grade = 4.5;
            } else if (majorSubjectCreditGrade[2].equals("A0")) {
                grade = 4.0;
            } else if (majorSubjectCreditGrade[2].equals("B+")) {
                grade = 3.5;
            } else if (majorSubjectCreditGrade[2].equals("B0")) {
                grade = 3.0;
            } else if (majorSubjectCreditGrade[2].equals("C+")) {
                grade = 2.5;
            } else if (majorSubjectCreditGrade[2].equals("C0")) {
                grade = 2.0;
            } else if (majorSubjectCreditGrade[2].equals("D+")) {
                grade = 1.5;
            } else if (majorSubjectCreditGrade[2].equals("D0")) {
                grade = 1.0;
            } else if (majorSubjectCreditGrade[2].equals("F")) {
                grade = 0.0;
            }

            if (!majorSubjectCreditGrade[2].equals("P") &&
                    !majorSubjectCreditGrade[2].equals("NP")) {

                totalGrade += grade;
                subjectCount++;
            }
        }

        double average = totalGrade / subjectCount;

        System.out.printf("<평점 평균>\n");
        System.out.printf("%.2f\n", average);
    }
}
*/