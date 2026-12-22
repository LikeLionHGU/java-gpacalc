package gpacalc;

public enum Grade {

    APlus("A+", 4.5),
    A("A0", 4.0),
    BPlus("B+", 3.5),
    B("B0", 3.0),
    CPlus("C+", 2.5),
    C("C0", 2.0),
    DPlus("D+", 1.5),
    D("D0", 1.0),
    F("F", 0.0),
    P("P", 0),
    NP("NP", 0);
    private String name;
    private double grade;
    Grade(String name, double value) {
        this.name =name;
        this.grade = value;
    }

    public static Grade from(String text) {
        for (Grade g : values()) {
            if (g.name.equals(text)) {
                return g;
            }
        }
        throw new IllegalArgumentException("Grade not exist");
    }

    public double getGrade() {
        return grade;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setGrade(double grade) {
        this.grade = grade;
    }

    public boolean earnsCredit() {
        if (!name.equals("NP") && !name.equals("F")) {
            return true;
        }
        return false;
    }

    public boolean countsInGpa() {
        if (!name.equals("NP") && !name.equals("P")) {
            return true;
        }
        return false;
    }
}
