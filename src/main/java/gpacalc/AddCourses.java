package gpacalc;

import java.util.ArrayList;

public class AddCourses {
    private ArrayList<Course> courseMList = new ArrayList<>();
    private ArrayList<Course> courseEList = new ArrayList<>();

    public void addM(String input) throws IllegalArgumentException{
        String[] courses = input.split(",");

        for(String item : courses){
            String[] items = item.split("-");

            if(items[0].length()>10 || items[0].isEmpty()) {
                throw new IllegalArgumentException("과목명은 1~10자 사이여야 합니다.");
            }
            String name = items[0];

            int credit = Integer.parseInt(items[1]);
            if(credit<1 || credit>4){
                throw new IllegalArgumentException("학점 범위를 벗어났습니다.");
            }

            String grade;
            if(items[2].equals("A+")||items[2].equals("A0")||items[2].equals("B+")||items[2].equals("B0")||items[2].equals("C+")||items[2].equals("C0")||items[2].equals("D+")||items[2].equals("D0")||items[2].equals("F")||items[2].equals("P")||items[2].equals("NP")){
                grade = items[2];
            }
            else{
                throw new IllegalArgumentException("성적 범위를 벗어났습니다.");
            }

            Course course = new Course(name,credit,grade);
            courseMList.add(course);
        }
    }

    public void addE(String input) throws IllegalArgumentException{
        String[] courses = input.split(",");

        for(String item : courses){
            String[] items = item.split("-");
            if(items[0].length()>10 || items[0].isEmpty()){
                throw new IllegalArgumentException("과목명은 1~10자 사이여야 합니다.");
            }
            String name = items[0];

            int credit = Integer.parseInt(items[1]);
            if(credit<1 || credit>4){
                throw new IllegalArgumentException("학점 범위를 벗어났습니다.");
            }

            String grade;
            if(items[2].equals("A+")||items[2].equals("A0")||items[2].equals("B+")||items[2].equals("B0")||items[2].equals("C+")||items[2].equals("C0")||items[2].equals("D+")||items[2].equals("D0")||items[2].equals("F")||items[2].equals("P")||items[2].equals("NP")){
                grade = items[2];
            }
            else{
                throw new IllegalArgumentException("성적 범위를 벗어났습니다.");
            }

            Course course = new Course(name,credit,grade);
            courseEList.add(course);
        }
    }

    public ArrayList<Course> getCourseMList() {
        return courseMList;
    }
    public void setCourseMList(ArrayList<Course> courseMList) {
        this.courseMList = courseMList;
    }

    public ArrayList<Course> getCourseEList() {
        return courseEList;
    }
    public void setCourseEList(ArrayList<Course> courseEList) {
        this.courseEList = courseEList;
    }
}
