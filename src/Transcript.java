import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public final class Transcript {
    private final List<CourseResult> results; 

    public Transcript() {
        this.results = new ArrayList<>();
    }

    public void addCourseResult(CourseResult r) {
        if (r != null) {
            results.add(r);
        }
    }

    public double gpa4() {
        if (results.isEmpty()) return 0.0;

        double totalPoints = 0;
        int totalCredits = 0;

        for (CourseResult r : results) {
            double p = point4(r.getScore());
            totalPoints += p * r.getCredits();
            totalCredits += r.getCredits();
        }

        if (totalCredits == 0) return 0.0;
        double gpa = totalPoints / totalCredits;
        return Math.round(gpa * 10.0) / 10.0;
    }

    private double point4(double score) {
        if (score >= 8.5) return 4.0;
        if (score >= 7.0) return 3.0;
        if (score >= 5.5) return 2.0;
        if (score >= 4.0) return 1.0;
        return 0.0;
    }

    public int failedCount() {
        int c = 0; 
        for (CourseResult r : results) {
            if (r.getScore() < 5.0 ) c++; 
        }
        
        return c; 
    }

    public List<CourseResult> getResults() {
        return new ArrayList<>(results); 

        //return Collections.unmodifiableList(new ArrayList<>(results));
    }

}
