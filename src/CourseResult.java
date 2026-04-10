public class CourseResult implements GradeItem {
    String courseID; 
    int credits; 
    double score; 

    public CourseResult(String courseID, int credits, double score) {
        if (courseID == null || courseID.trim().isEmpty()) throw new IllegalArgumentException("courseID must be non-empty"); 
        if (credits <= 0) throw new IllegalArgumentException("credits must be greater than 0");
        if (score < 0.0 || score > 10.0 ) throw new IllegalArgumentException("score must be in the range [0.0, 10.0]");

        this.courseID = courseID; 
        this.credits = credits; 
        this.score = score; 
    }

    String getCourse() {
        return courseID; 
    }

    @Override
    public int getCredits() {
        return credits;
    }

    @Override
    public double getScore() {
        return score; 
    }




}
