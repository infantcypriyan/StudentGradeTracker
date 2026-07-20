import java.util.ArrayList;
import java.util.Scanner;

public class StudentGradeTracker {
    static class Student {
        String name;
        double score;

        Student(String name, double score) {
            this.name = name;
            this.score = score;
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Student> students = new ArrayList<>();

        while (true ) {
            System.out.println("\n===== Student Grade Tracker =====");
            System.out.println("1. Add Student");
            System.out.println("2. View Summary Report");
            System.out.println("3. Exit");
            System.out.print("Choose an option: ");

            int choice;
            try {
                choice = Integer.parseInt(sc.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter a number.");
                continue;
            }

            switch (choice) {
                case 1:
                    addStudent(sc, students);
                    break;
                case 2:
                    showSummary(students);
                    break;
                case 3:
                    System.out.println("Exiting program. Goodbye!");
                    sc.close();
                    return;
                default:
                    System.out.println("Invalid option. Try again.");
            }
        }
    }

    private static void addStudent(Scanner sc, ArrayList<Student> students) {
        System.out.print("Enter student name: ");
        String name = sc.nextLine().trim();

        double score;
        while (true) {
            System.out.print("Enter score (0-100): ");
            try {
                score = Double.parseDouble(sc.nextLine().trim());
                if (score < 0 || score > 100) {
                    System.out.println("Score must be between 0 and 100.");
                    continue;
                }
                break;
            } catch (NumberFormatException e) {
                System.out.println("Invalid number. Try again.");
            }
        }

        students.add(new Student(name, score));
        System.out.println("Student added successfully.");
    }

    private static void showSummary(ArrayList<Student> students) {
        if (students.isEmpty()) {
            System.out.println("No student records available yet.");
            return;
        }

        double total = 0;
        Student highest = students.get(0);
        Student lowest = students.get(0);

        for (Student s : students) {
            total += s.score;
            if (s.score > highest.score) highest = s;
            if (s.score < lowest.score) lowest = s;
        }

        double average = total / students.size();

        System.out.println("\n----- Summary Report -----");
        System.out.printf("%-15s %-10s%n", "Name", "Score");
        System.out.println("---------------------------");
        for (Student s : students) {
            System.out.printf("%-15s %-10.2f%n", s.name, s.score);
        }
        System.out.println("---------------------------");
        System.out.printf("Total Students : %d%n", students.size());
        System.out.printf("Average Score  : %.2f%n", average);
        System.out.printf("Highest Score  : %s (%.2f)%n", highest.name, highest.score);
        System.out.printf("Lowest Score   : %s (%.2f)%n", lowest.name, lowest.score);
    }
}
