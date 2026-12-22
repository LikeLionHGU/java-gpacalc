package gpacalc;

public class Validation {
    public static void validateCourseName(String course) {
        if (course.isBlank() || course.length() > 10) {
            throw new IllegalArgumentException("과목명은 공백 포함 10자 이내이며, 공백만으로 구성될 수 없다.");
        }
    }

    public static void validateCourseCredit(int credit) {
        if (credit != 1 && credit != 2 && credit != 3 && credit != 4) {
            throw new IllegalArgumentException("Credit must be 1, 2, 3 or 4");
        }
    }

    public static void validateCourseGrade(String grade) {
        for (Grade g : Grade.values()) {
            if (g.getName().equals(grade)) {
                return;
            }
        }
        throw new IllegalArgumentException("Grade not exist") ;
    }
}
