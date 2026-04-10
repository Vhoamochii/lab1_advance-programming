import java.util.Collections;
import java.util.EnumMap;
import java.util.Map;

public final class CohortStats {
    private final String cohort;
    private final int total;
    private final Map<Classification, Integer> counts;
    private final int regularCount;
    private final int honorsCount;

    public CohortStats(String cohort, int total, Map<Classification, Integer> counts, int regularCount, int honorsCount) {
        this.cohort = cohort;
        this.total = total;

        Map<Classification, Integer> countsCopy = new EnumMap<>(counts);
        this.counts = Collections.unmodifiableMap(countsCopy);

        this.regularCount = regularCount;
        this.honorsCount = honorsCount;
    }

    public String getCohort() {
        return cohort; 
    }

    public int getTotal() {
        return total;
    }

    public Map<Classification, Integer> getCounts() {
        return new EnumMap<>(this.counts);
    }

    public int getRegularCount() {
        return regularCount;
    }

    public int getHonorsCount() {
        return honorsCount;
    }

}
