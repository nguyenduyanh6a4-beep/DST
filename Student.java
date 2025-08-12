package student;

// Student.java
public class Student {
    private final String id;
    private String name;
    private double score;

    public Student(String id, String name, double score) {
        if (id == null || id.trim().isEmpty()) throw new IllegalArgumentException("id required");
        this.id = id.trim();
        this.name = (name == null) ? "" : name.trim();
        this.score = score;
    }

    public String getId() { return id; }
    public String getName() { return name; }
    public double getScore() { return score; }

    public void setName(String name) { this.name = name; }
    public void setScore(double score) { this.score = score; }

    @Override
    public String toString() {
        return String.format("Student{id='%s', name='%s', score=%.2f}", id, name, score);
    }
}
