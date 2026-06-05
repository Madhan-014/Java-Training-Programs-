import java.util.ArrayList;
import java.util.List;

public class EmployeeManagementSystem {
    private abstract static class Employee {
        private final int employeeId;
        private final String name;

        private Employee(int employeeId, String name) {
            this.employeeId = employeeId;
            this.name = name;
        }

        protected abstract double calculateSalary();

        @Override
        public String toString() {
            return "ID: " + employeeId + ", Name: " + name + ", Salary: " + String.format("%.2f", calculateSalary());
        }
    }

    private static final class FullTimeEmployee extends Employee {
        private final double monthlySalary;

        private FullTimeEmployee(int employeeId, String name, double monthlySalary) {
            super(employeeId, name);
            this.monthlySalary = monthlySalary;
        }

        @Override
        protected double calculateSalary() {
            return monthlySalary;
        }
    }

    private static final class PartTimeEmployee extends Employee {
        private final int hoursWorked;
        private final double hourlyRate;

        private PartTimeEmployee(int employeeId, String name, int hoursWorked, double hourlyRate) {
            super(employeeId, name);
            this.hoursWorked = hoursWorked;
            this.hourlyRate = hourlyRate;
        }

        @Override
        protected double calculateSalary() {
            return hoursWorked * hourlyRate;
        }
    }

    public static void main(String[] args) {
        List<Employee> employees = new ArrayList<>();
        employees.add(new FullTimeEmployee(101, "Asha", 52000));
        employees.add(new PartTimeEmployee(102, "Kiran", 96, 350));
        employees.add(new FullTimeEmployee(103, "Rahul", 61000));

        for (Employee employee : employees) {
            System.out.println(employee);
        }
    }
}
