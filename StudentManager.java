package student;// StudentManager.java
import java.util.*;

public class StudentManager {
    private final Map<String, Student> index; // quick lookup by id
    private final List<Student> students;     // primary storage for iteration/sorting

    public StudentManager() {
        index = new HashMap<>();
        students = new ArrayList<>();
    }

    public boolean addStudent(Student s) {
        if (s == null) throw new IllegalArgumentException("Student cannot be null");
        if (index.containsKey(s.getId())) return false; // duplicate id not allowed
        index.put(s.getId(), s);
        students.add(s);
        return true;
    }

    public boolean removeStudent(String id) {
        Student s = index.remove(id);
        if (s == null) return false;
        // remove from list (O(n))
        Iterator<Student> it = students.iterator();
        while (it.hasNext()) {
            if (it.next().getId().equals(id)) {
                it.remove();
                break;
            }
        }
        return true;
    }

    public boolean updateScore(String id, double newScore) {
        Student s = index.get(id);
        if (s == null) return false;
        s.setScore(newScore);
        return true;
    }

    public Student findStudent(String id) {
        return index.get(id);
    }

    // returns new list sorted descending by score
    public List<Student> getAllSortedByScoreDesc() {
        List<Student> copy = new ArrayList<>(students);
        copy.sort((a, b) -> Double.compare(b.getScore(), a.getScore()));
        return copy;
    }

    // top K students by score (K capped by size)
    public List<Student> getTopK(int k) {
        if (k <= 0) return Collections.emptyList();
        List<Student> sorted = getAllSortedByScoreDesc();
        return sorted.subList(0, Math.min(k, sorted.size()));
    }

    public int size() {
        return students.size();
    }

    // Simple print convenience
    public void printAllSorted() {
        List<Student> s = getAllSortedByScoreDesc();
        System.out.println("Students sorted by score (desc):");
        int rank = 1;
        for (Student st : s) {
            System.out.printf("%2d. %s (id=%s) score=%.2f%n", rank++, st.getName(), st.getId(), st.getScore());
        }
    }
}
