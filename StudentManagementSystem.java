import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class StudentManagementSystem {
    private static final class Student {
        private final int rollNumber;
        private final String name;
        private final String department;

        private Student(int rollNumber, String name, String department) {
            this.rollNumber = rollNumber;
            this.name = name;
            this.department = department;
        }

        @Override
        public String toString() {
            return "Roll: " + rollNumber + ", Name: " + name + ", Department: " + department;
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        List<Student> students = new ArrayList<>();

        while (true) {
            System.out.println("1. Add student");
            System.out.println("2. View students");
            System.out.println("3. Search by roll number");
            System.out.println("4. Exit");
            System.out.print("Choose option: ");

            int option = scanner.nextInt();
            scanner.nextLine();

            if (option == 1) {
                System.out.print("Roll number: ");
                int rollNumber = scanner.nextInt();
                scanner.nextLine();
                System.out.print("Name: ");
                String name = scanner.nextLine();
                System.out.print("Department: ");
                String department = scanner.nextLine();
                students.add(new Student(rollNumber, name, department));
                System.out.println("Student added");
            } else if (option == 2) {
                if (students.isEmpty()) {
                    System.out.println("No students found");
                } else {
                    for (Student student : students) {
                        System.out.println(student);
                    }
                }
            } else if (option == 3) {
                System.out.print("Enter roll number: ");
                int rollNumber = scanner.nextInt();
                boolean found = false;
                for (Student student : students) {
                    if (student.rollNumber == rollNumber) {
                        System.out.println(student);
                        found = true;
                        break;
                    }
                }
                if (!found) {
                    System.out.println("Student not found");
                }
            } else if (option == 4) {
                System.out.println("Exiting");
                return;
            } else {
                System.out.println("Invalid option");
            }
            System.out.println();
        }
    }
}
