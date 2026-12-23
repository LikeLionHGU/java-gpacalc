package gpacalc;

public class Major extends Course {

    public Major(String name, int credit, String grade) {
        super(name, credit, grade);
    }

    @Override
    public String getType() {
        return "[전공]";
    }

    @Override
    public boolean isMajor() {
        return true;
    }
}