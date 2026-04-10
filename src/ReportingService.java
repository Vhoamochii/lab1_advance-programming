import java.util.*;

public class ReportingService {
    private final StudentRepository repo;

    public ReportingService(StudentRepository repo) {
        if (repo == null) throw new IllegalArgumentException("Repository must not be null");
        this.repo = repo;
    }

    public Map<Classification, List<Student>> groupByClassification(ClassificationPolicy policy) {
        if (policy == null) throw new IllegalArgumentException("Policy must not be null");
        List<Student> all = repo.findAll();
        Map<Classification, List<Student>> grs = new LinkedHashMap<>();
        for (Student s : all) {
            Classification c = policy.classify(s);
            grs.computeIfAbsent(c, k->new ArrayList<>()).add(s);
        }

        return grs;
    }

    public List<Student> topKByGpa(int k) {
        if (k <= 0) return Collections.emptyList();
        List<Student> s = new ArrayList<>(repo.findAll());
        s.sort((s1, s2) -> {
            double g1 = s1.getGpa4();
            double g2 = s2.getGpa4();
            if (g1 != g2) return Double.compare(g2, g1);

            int dis1 = s1.getDisciplineScore();
            int dis2 = s2.getDisciplineScore(); 
            if (dis1 != dis2) return Integer.compare(dis2, dis1);

            int failed1 = s1.failedCount();
            int failed2 = s2.failedCount(); 
            if (failed1 != failed2) return Integer.compare(failed2, failed1);

            return s2.getEnglishName().compareTo(s1.getEnglishName());
        });

        int returnVal = Math.min(k, s.size());
        return s.subList(0, returnVal);
    }

    public CohortStats statsByCohort(String cohort, ClassificationPolicy policy) {
        if (policy == null) throw new IllegalArgumentException("Policy must not be null");
        String c = (cohort == null) ? "" : cohort.trim();
        List<Student> all = repo.findAll();
        int total = 0;
        int regular = 0;
        int honors = 0;
        Map<Classification, Integer> counts = new EnumMap<>(Classification.class);
        for (Classification cl : Classification.values()) counts.put(cl, 0);

        for (Student s : all) {
            if (c.equals(s.getCohort())) {
                total++;
                Classification cl = policy.classify(s);
                counts.put(cl, counts.get(cl) + 1);
                if (s instanceof RegularStudent) regular++;
                else if (s instanceof HonorsStudent) honors++;
            }
        }
        return new CohortStats(c, total, counts, regular, honors);
    }
 


}
