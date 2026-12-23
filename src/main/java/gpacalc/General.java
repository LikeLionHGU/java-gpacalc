package gpacalc;

public class General extends Course {

    public General(String name, int credit, String grade) {
        super(name, credit, grade);
    }

    @Override
    public String getType() {
        return "[교양]";
    }
}