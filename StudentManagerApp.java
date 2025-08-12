package student;// StudentManagerApp.java
import java.util.List;
import java.util.Scanner;

public class StudentManagerApp {
    public static void main(String[] args) {
        StudentManager mgr = new StudentManager();

        // sample data
        mgr.addStudent(new Student("S001", "Nguyen Duy Anh", 7.0));
        mgr.addStudent(new Student("S002", "Doan Van An", 9.0));
        mgr.addStudent(new Student("S003", "li Thong", 6.5));
        mgr.addStudent(new Student("S004", "Nguyen Chi Mai", 8.5)); // tie score
        mgr.addStudent(new Student("S005", "Nguyen Duy Phu", 7.75));

        // show all sorted
        mgr.printAllSorted();
        System.out.println();

        // show top 3
        List<Student> top3 = mgr.getTopK(3);
        System.out.println("Top 3 students:");
        int pos = 1;
        for (Student s : top3) {
            System.out.printf("%d) %s - %.2f (id=%s)%n", pos++, s.getName(), s.getScore(), s.getId());
        }
        System.out.println();

        // interactive demo: update and remove
        System.out.println("Interactive demo: update score and remove a student");
        System.out.println("Before update (Charlie): " + mgr.findStudent("S003"));
        mgr.updateScore("S003", 88.0);
        System.out.println("After update (Charlie): " + mgr.findStudent("S003"));
        System.out.println();

        System.out.println("Removing student S005 (Evan). Success? " + mgr.removeStudent("S005"));
        System.out.println("List after removal:");
        mgr.printAllSorted();

        // optionally read from console for more operations
        System.out.println("\nEnd of demo. You can extend the main to accept user input or load from file.");
    }
}
