package student;

import java.util.NoSuchElementException;

// StudentManagerTest.java
public class StudentManagerTest {
    public static void main(String[] args) {
        StudentManager mgr = new StudentManager();

        System.out.println("=== TEST RESULTS ===");

        // Test 1: Add a valid student
        try {
            mgr.addStudent(new Student("S001", "Nguyen Duy Phu", 9.0));
            System.out.println("[PASS] Added valid student S001");
        } catch (Exception e) {
            System.out.println("[FAIL] " + e.getMessage());
        }

        // Test 2: Add a duplicate ID
        try {
            mgr.addStudent(new Student("S001", "Doan Van An", 8.0));
            System.out.println("[FAIL] Duplicate ID not caught");
        } catch (IllegalStateException e) {
            System.out.println("[PASS] Duplicate ID detected");
        } catch (Exception e) {
            System.out.println("[FAIL] Unexpected exception: " + e.getMessage());
        }

        // Test 3: Invalid score
        try {
            mgr.addStudent(new Student("S002", "Nguyen Chi Mai", 9.0));
            System.out.println("[FAIL] Invalid score not caught");
        } catch (IllegalArgumentException e) {
            System.out.println("[PASS] Invalid score detected");
        } catch (Exception e) {
            System.out.println("[FAIL] Unexpected exception: " + e.getMessage());
        }

        // Test 4: Remove non-existent student
        try {
            mgr.removeStudent("S999");
            System.out.println("[FAIL] Removed non-existent student");
        } catch (NoSuchElementException e) {
            System.out.println("[PASS] Removal of non-existent student detected");
        } catch (Exception e) {
            System.out.println("[FAIL] Unexpected exception: " + e.getMessage());
        }

        // Test 5: Update score of non-existent student
        try {
            mgr.updateScore("S888", 85);
            System.out.println("[FAIL] Updated non-existent student");
        } catch (NoSuchElementException e) {
            System.out.println("[PASS] Update of non-existent student detected");
        } catch (Exception e) {
            System.out.println("[FAIL] Unexpected exception: " + e.getMessage());
        }

        // Test 6: Valid update
        try {
            mgr.addStudent(new Student("S003", "Nguyen Duy Anh", 70));
            mgr.updateScore("S003", 95);
            System.out.println("[PASS] Updated score for S003 to 95");
        } catch (Exception e) {
            System.out.println("[FAIL] " + e.getMessage());
        }

        // Final list
        System.out.println("\nFinal sorted list:");
        mgr.getAllSortedByScoreDesc().forEach(System.out::println);
    }
}
