package university;

public enum StudentLevel {

    UNDERGRADUATE("Undergraduate", 6, 180),
    MASTERS("Masters", 4, 120),
    DOCTORAL("Doctoral", 2, 60);

    private final String label;
    private final int maxCourses;
    private final int creditsToGraduate;

    StudentLevel(String label, int maxCourses, int creditsToGraduate) {
        this.label = label;
        this.maxCourses = maxCourses;
        this.creditsToGraduate = creditsToGraduate;
    }

    public String getLabel() {
        return label;
    }

    public int getMaxCourses() {
        return maxCourses;
    }

    public int getCreditsToGraduate() {
        return creditsToGraduate;
    }
}