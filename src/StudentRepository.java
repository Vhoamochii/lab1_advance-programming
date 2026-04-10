import java.util.*;

public class StudentRepository {
    private final List<Student> students = new ArrayList<>();

    public void add(Student s) {
        students.add(s);
    }

    public List<Student> findAll() {
        return Collections.unmodifiableList(students);      // encapsulation 
    }
}
