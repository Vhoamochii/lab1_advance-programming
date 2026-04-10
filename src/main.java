public class main {

    public static void main(String[] args) {
        test_TC2_null_transcript();
    }

    // ===== TEST =====
    public static void test_T1_empty_transcript() {
        Transcript t1 = new Transcript();

        assertEqDouble("T1 empty GPA", 0.0, t1.gpa4());
        assertEqInt("T1 empty failed", 0, t1.failedCount());
    }

    public static void test_T2_single_course() {
        Transcript t2 = new Transcript();

        t2.addCourseResult(new CourseResult("C1", 3, 8.5));

        assertEqDouble("T2 single 8.5 GPA", 4.0, t2.gpa4());
        assertEqInt("T2 failed=0", 0, t2.failedCount());
    }

    public static void test_TC2_null_transcript() {
        assertThrows(
            "TC2 transcript=null rejected",
            Throwable.class,
            () -> new RegularStudent("S1", "Le Van An", "K20", "CSE", 80, null)
        );
    }


    public static void test_TC1_trim_fields() {
    RegularStudent tc1 = new RegularStudent(
        "  S2  ",
        "  Le Van An  ",
        "  K20 ",
        " CSE  ",
        80,
        new Transcript()
    );

        assertEqInt("TC1a id trimmed", 1, tc1.getId().equals("S2") ? 1 : 0);
        assertEqInt("TC1b name trimmed", 1, tc1.getFullName().equals("Le Van An") ? 1 : 0);
        assertEqInt("TC1c cohort trimmed", 1, tc1.getCohort().equals("K20") ? 1 : 0);
        assertEqInt("TC1d major trimmed", 1, tc1.getMajor().equals("CSE") ? 1 : 0);
    }

    public static void test_TC3_discipline_bounds() {
        RegularStudent tc3a = new RegularStudent(
            "S4", "Le Van An", "K20", "CSE", 0, new Transcript()
        );

        RegularStudent tc3b = new RegularStudent(
            "S5", "Le Van An", "K20", "CSE", 100, new Transcript()
        );

        assertEqInt("TC3a discipline=0 ok", 0, tc3a.getDisciplineScore());
        assertEqInt("TC3b discipline=100 ok", 100, tc3b.getDisciplineScore());
    }









    // ===== ASSERT FUNCTIONS =====
    public static void assertEqDouble(String testName, double expected, double actual) {
        if (Math.abs(expected - actual) < 1e-6) {
            System.out.println("[PASS] " + testName);
        } else {
            System.out.println("[FAIL] " + testName +
                    " | Expected: " + expected +
                    " | Actual: " + actual);
        }
    }

    public static void assertEqInt(String testName, int expected, int actual) {
        if (expected == actual) {
            System.out.println("[PASS] " + testName);
        } else {
            System.out.println("[FAIL] " + testName +
                    " | Expected: " + expected +
                    " | Actual: " + actual);
        }
    }

    public static void assertThrows(String testName, Class<?> expected, Runnable code) {
        try {
            code.run();
            System.out.println("[FAIL] " + testName + " | No exception thrown");
        } catch (Throwable e) {
            if (expected.isInstance(e)) {
                System.out.println("[PASS] " + testName);
            } else {
                System.out.println("[FAIL] " + testName +
                        " | Wrong exception type: " + e.getClass().getName());
            }
        }
    }

}