import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

/**
 * Student Grade Tracker
 * ----------------------
 * Console-based Java application to input and manage student grades,
 * calculate average/highest/lowest scores, and display a summary report.
 *
 * CodeAlpha Java Programming Internship - Task 1
 */
public class StudentGradeTracker {

    private static final List<Student> students = new ArrayList<>();
    private static final Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        System.out.println("=========================================");
        System.out.println("   STUDENT GRADE TRACKER - CodeAlpha");
        System.out.println("=========================================");

        boolean running = true;
        while (running) {
            printMenu();
            int choice = readInt("Enter your choice: ");

            switch (choice) {
                case 1 -> addStudent();
                case 2 -> addGradeToStudent();
                case 3 -> displaySummaryReport();
                case 4 -> displayClassStatistics();
                case 5 -> {
                    System.out.println("Exiting... Thank you for using Student Grade Tracker!");
                    running = false;
                }
                default -> System.out.println("Invalid choice. Please try again.\n");
            }
        }
        scanner.close();
    }

    private static void printMenu() {
        System.out.println("\n--------- MENU ---------");
        System.out.println("1. Add New Student");
        System.out.println("2. Add Grade to Student");
        System.out.println("3. Display Summary Report");
        System.out.println("4. Display Class Statistics");
        System.out.println("5. Exit");
        System.out.println("-------------------------");
    }

    private static void addStudent() {
        System.out.print("Enter student name: ");
        String name = scanner.nextLine().trim();
        System.out.print("Enter roll number: ");
        String roll = scanner.nextLine().trim();

        if (findStudent(roll) != null) {
            System.out.println("A student with this roll number already exists!\n");
            return;
        }

        students.add(new Student(name, roll));
        System.out.println("Student added successfully!\n");
    }

    private static void addGradeToStudent() {
        if (students.isEmpty()) {
            System.out.println("No students available. Please add a student first.\n");
            return;
        }
        System.out.print("Enter roll number: ");
        String roll = scanner.nextLine().trim();
        Student s = findStudent(roll);

        if (s == null) {
            System.out.println("Student not found!\n");
            return;
        }

        double grade = readDouble("Enter grade (0-100): ");
        if (grade < 0 || grade > 100) {
            System.out.println("Invalid grade. Must be between 0 and 100.\n");
            return;
        }
        s.addGrade(grade);
        System.out.println("Grade added successfully!\n");
    }

    private static void displaySummaryReport() {
        if (students.isEmpty()) {
            System.out.println("No students to display.\n");
            return;
        }
        System.out.println("\n============== SUMMARY REPORT ==============");
        for (Student s : students) {
            System.out.println(s);
        }
        System.out.println("=============================================\n");
    }

    private static void displayClassStatistics() {
        if (students.isEmpty()) {
            System.out.println("No students to calculate statistics.\n");
            return;
        }

        double classTotal = 0;
        int gradeCount = 0;
        Student topStudent = students.get(0);

        for (Student s : students) {
            for (double g : s.getGrades()) {
                classTotal += g;
                gradeCount++;
            }
            if (s.getAverage() > topStudent.getAverage()) {
                topStudent = s;
            }
        }

        double classAverage = gradeCount == 0 ? 0 : classTotal / gradeCount;

        System.out.println("\n============ CLASS STATISTICS ============");
        System.out.printf("Total Students     : %d%n", students.size());
        System.out.printf("Class Average      : %.2f%n", classAverage);
        System.out.printf("Top Performer      : %s (Avg: %.2f)%n", topStudent.getName(), topStudent.getAverage());
        System.out.println("============================================\n");
    }

    private static Student findStudent(String roll) {
        for (Student s : students) {
            if (s.getRollNumber().equalsIgnoreCase(roll)) return s;
        }
        return null;
    }

    private static int readInt(String prompt) {
        System.out.print(prompt);
        while (!scanner.hasNextInt()) {
            System.out.print("Please enter a valid number: ");
            scanner.next();
        }
        int value = scanner.nextInt();
        scanner.nextLine();
        return value;
    }

    private static double readDouble(String prompt) {
        System.out.print(prompt);
        while (!scanner.hasNextDouble()) {
            System.out.print("Please enter a valid number: ");
            scanner.next();
        }
        double value = scanner.nextDouble();
        scanner.nextLine();
        return value;
    }
}
