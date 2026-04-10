public class StrictPolicy implements ClassificationPolicy {
    @Override
    public Classification classify(Student s) {
        int fails = s.failedCount();
        double gpa = s.getGpa4();

        if (fails >= 1 || gpa < 2.2) return Classification.FAIL;
        if (gpa >= 2.2 && gpa < 2.7) return Classification.PASS;
        if (gpa >= 2.7 && gpa < 3.3) return Classification.FAIR;
        if (gpa >= 3.3 && gpa < 3.7) return Classification.GOOD;
        if (gpa >= 3.7 && fails == 0) return Classification.EXCELLENT;

        return Classification.GOOD;
    }
}
