public class StandardPolicy implements ClassificationPolicy {
    @Override
    public Classification classify(Student s) {
        int fails = s.failedCount();
        double gpa = s.getGpa4();

        if (fails >= 2 || gpa < 2.0) return Classification.FAIL;
        if (gpa >= 2.0 && gpa < 2.5) return Classification.PASS;
        if (gpa >= 2.5 && gpa < 3.2) return Classification.FAIR;
        if (gpa >= 3.2 && gpa < 3.6) return Classification.GOOD;
        if (gpa >= 3.6 && fails == 0) return Classification.EXCELLENT;

        return Classification.GOOD;
    }
}