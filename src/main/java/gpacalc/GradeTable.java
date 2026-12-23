package gpacalc;

public class GradeTable {
    public static double getPoint(String grade) {
        switch (grade) {
            case "A+":
                return 4.5;
            case "A0":
                return 4.0;
            case "B+":
                return 3.5;
            case "B0":
                return 3.0;
            case "C+":
                return 2.5;
            case "C0":
                return 2.0;
            case "D+":
                return 1.5;
            case "D0":
                return 1.0;
            case "F", "P", "NP":
                return 0.0;
        }
        return 0;
    }

    public static boolean isPassFail(String grade) {
        if (grade.equals("P") || grade.equals("NP")) {
            return true;
        }
        return false;
    }

    public static boolean isEarned(String grade) {
        if (grade.equals("F") || grade.equals("NP")) {
            return false;
        }
        return true;
    }

}
