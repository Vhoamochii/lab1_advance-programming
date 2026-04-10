import java.util.Arrays;

public abstract class Student {
    protected String id;
    protected String fullName;
    protected String cohort;
    protected String major;
    protected int disciplineScore;
    protected Transcript transcript;

    protected Student(String id, String fullName, String cohort, String major,
                      int disciplineScore, Transcript transcript) {
        // Validation + trim for each attribute
        if (id == null || (id = id.trim()).isEmpty()) {
            throw new IllegalArgumentException("ID must not be empty");
        }
        this.id = id;

        if (fullName == null || (fullName = fullName.trim()).isEmpty()) {
            throw new IllegalArgumentException("Full name must not be empty");
        }
        this.fullName = fullName;

        if (cohort == null || (cohort = cohort.trim()).isEmpty()) {
            throw new IllegalArgumentException("Cohort must not be empty");
        }
        this.cohort = cohort;

        if (major == null || (major = major.trim()).isEmpty()) {
            throw new IllegalArgumentException("Major must not be empty");
        }
        this.major = major;

        if (disciplineScore < 0 || disciplineScore > 100) {
            throw new IllegalArgumentException("Discipline score must be in [0, 100]");
        }
        this.disciplineScore = disciplineScore;

        if (transcript == null) {
            throw new IllegalArgumentException("Transcript must not be null");
        }
        this.transcript = new Transcript();
        for (CourseResult r : transcript.getResults()) {
            this.transcript.addCourseResult(r);   // CourseResult immutable to ensure encapsulation
        }
    }

    public String getId() { return id; }
    public String getFullName() { return fullName; }
    public String getCohort() { return cohort; }
    public String getMajor() { return major; }
    public int getDisciplineScore() { return disciplineScore; }
    protected Transcript getTranscript() {
        Transcript copy = new Transcript();
        // CourseResult immutable ensure encapsulation
        for (CourseResult r : transcript.getResults()) {
            copy.addCourseResult(r);
        }
        return copy;
    }

    public void setCohort(String cohort) {
        if (cohort == null || (cohort = cohort.trim()).isEmpty()) {
            throw new IllegalArgumentException("Cohort must not be empty");
        }
        this.cohort = cohort;
    }

    public void setMajor(String major) {
        if (major == null || (major = major.trim()).isEmpty()) {
            throw new IllegalArgumentException("Major must not be empty");
        }
        this.major = major;
    }

    public void setDisciplineScore(int score) {
        if (score < 0 || score > 100) {
            throw new IllegalArgumentException("Discipline score must be in [0, 100]");
        }
        this.disciplineScore = score;
    }

    public String getEnglishName() {
        String[] parts = fullName.split("\\s+");
        if (parts.length < 2) return fullName;

        String familyName = parts[0];
        String[] middleAndGiven = Arrays.copyOfRange(parts, 1, parts.length);
        return String.join("-", middleAndGiven) + " " + familyName;
    }

    public double getGpa4() {
        return transcript.gpa4();
    }

    public int failedCount() {
        return transcript.failedCount();
    }

    public abstract double tuitionDiscountRate();
}