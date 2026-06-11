import java.util.ArrayList;
import java.util.Scanner;

class Student {
    String name;
    double grade;

    public Student(String name, double grade) {
        this.name = name;
        this.grade = grade;
    }
}

public class GradeTracker {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ArrayList<Student> students = new ArrayList<>();
        
        System.out.println("=== Welcome to the Student Grade Tracker ===");
        
        while (true) {
            System.out.print("\nEnter student name (or type 'exit' to finish): ");
            String name = scanner.nextLine().trim();
            
            if (name.equalsIgnoreCase("exit")) {
                break;
            }
            
            if (name.isEmpty()) {
                System.out.println("Name cannot be empty. Please try again.");
                continue;
            }

            double grade = -1;
            while (grade < 0 || grade > 100) {
                System.out.print("Enter grade for " + name + " (0 - 100): ");
                try {
                    grade = Double.parseDouble(scanner.nextLine());
                    if (grade < 0 || grade > 100) {
                        System.out.println("Invalid grade. Please enter a value between 0 and 100.");
                    }
                } catch (NumberFormatException e) {
                    System.out.println("Invalid input. Please enter a valid number for the grade.");
                }
            }

            students.add(new Student(name, grade));
        }

        // Check if any data was entered before generating the report
        if (students.isEmpty()) {
            System.out.println("\nNo student data entered. Exiting program.");
        } else {
            displaySummaryReport(students);
        }
        
        scanner.close();
    }

    private static void displaySummaryReport(ArrayList<Student> students) {
        double total = 0;
        double highest = students.get(0).grade;
        double lowest = students.get(0).grade;
        String highestStudent = students.get(0).name;
        String lowestStudent = students.get(0).name;

        System.out.println("\n====================================");
        System.out.println("          SUMMARY REPORT            ");
        System.out.println("====================================");
        System.out.printf("%-20s | %-10s\n", "Student Name", "Grade");
        System.out.println("------------------------------------");

        for (Student student : students) {
            System.out.printf("%-20s | %-10.2f\n", student.name, student.grade);
            total += student.grade;

            if (student.grade > highest) {
                highest = student.grade;
                highestStudent = student.name;
            }
            if (student.grade < lowest) {
                lowest = student.grade;
                lowestStudent = student.name;
            }
        }

        double average = total / students.size();

        System.out.println("------------------------------------");
        System.out.printf("Average Score: %.2f\n", average);
        System.out.printf("Highest Score: %.2f (%s)\n", highest, highestStudent);
        System.out.printf("Lowest Score:  %.2f (%s)\n", lowest, lowestStudent);
        System.out.println("====================================");
    }
}