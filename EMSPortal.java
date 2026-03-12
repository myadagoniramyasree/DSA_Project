import java.util.*;

class Employee {
    String id;
    String name;
    String role;
    String password;
    int attendance;
    double monthlySalary;

    Employee(String id, String name, String role, String password, double monthlySalary) {
        this.id = id;
        this.name = name;
        this.role = role;
        this.password = password;
        this.monthlySalary = monthlySalary;
        this.attendance = 0;
    }
}

public class EMSPortal {

    static Scanner sc = new Scanner(System.in);
    static List<Employee> employees = new ArrayList<Employee>();

    public static void main(String[] args) {

        // Default Admin
        employees.add(new Employee("A101", "Admin", "admin", "admin123", 0));

        while (true) {
            System.out.println("\n==============================");
            System.out.println("        EMS PORTAL LOGIN      ");
            System.out.println("==============================");

            System.out.print("Enter ID: ");
            String id = sc.nextLine();

            System.out.print("Enter Password: ");
            String pass = sc.nextLine();

            Employee emp = authenticate(id, pass);

            if (emp != null) {
                System.out.println("Login Successful!");

                if (emp.role.equals("admin")) {
                    adminDashboard();
                } else {
                    employeeDashboard(emp);
                }
            } else {
                System.out.println("Invalid Credentials!");
            }
        }
    }

    static Employee authenticate(String id, String pass) {
        for (Employee e : employees) {
            if (e.id.equals(id) && e.password.equals(pass)) {
                return e;
            }
        }
        return null;
    }

    // ================= ADMIN DASHBOARD =================
    static void adminDashboard() {
        while (true) {
            System.out.println("\n===== ADMIN DASHBOARD =====");
            System.out.println("1. Add Employee");
            System.out.println("2. View Employees");
            System.out.println("3. View Attendance");
            System.out.println("4. Logout");

            System.out.print("Choose: ");
            int ch = Integer.parseInt(sc.nextLine());

            switch (ch) {
                case 1:
                    addEmployee();
                    break;
                case 2:
                    viewEmployees();
                    break;
                case 3:
                    viewAttendance();
                    break;
                case 4:
                    return;
                default:
                    System.out.println("Invalid Choice!");
            }
        }
    }

    static void addEmployee() {
        System.out.print("Enter Employee ID: ");
        String id = sc.nextLine();

        System.out.print("Enter Name: ");
        String name = sc.nextLine();

        System.out.print("Set Password: ");
        String pass = sc.nextLine();

        System.out.print("Enter Monthly Salary: ");
        double salary = Double.parseDouble(sc.nextLine());

        employees.add(new Employee(id, name, "employee", pass, salary));
        System.out.println("Employee Added Successfully!");
    }

    static void viewEmployees() {
        System.out.println("\nEmployee List:");
        for (Employee e : employees) {
            if (!e.role.equals("admin")) {
                System.out.println("ID: " + e.id + 
                                   " | Name: " + e.name + 
                                   " | Salary: " + e.monthlySalary);
            }
        }
    }

    static void viewAttendance() {
        System.out.println("\nAttendance Record:");
        for (Employee e : employees) {
            if (!e.role.equals("admin")) {
                System.out.println("Employee: " + e.name + 
                                   " | Days Present: " + e.attendance);
            }
        }
    }

    // ================= EMPLOYEE DASHBOARD =================
    static void employeeDashboard(Employee emp) {
        while (true) {
            System.out.println("\n===== EMPLOYEE DASHBOARD =====");
            System.out.println("Welcome, " + emp.name);
            System.out.println("1. Mark Attendance");
            System.out.println("2. View Profile");
            System.out.println("3. View Salary");
            System.out.println("4. Logout");

            System.out.print("Choose: ");
            int ch = Integer.parseInt(sc.nextLine());

            switch (ch) {
                case 1:
                    markAttendance(emp);
                    break;
                case 2:
                    viewProfile(emp);
                    break;
                case 3:
                    calculateSalary(emp);
                    break;
                case 4:
                    return;
                default:
                    System.out.println("Invalid Choice!");
            }
        }
    }

    static void markAttendance(Employee emp) {
        emp.attendance++;
        System.out.println("Attendance Marked Successfully!");
    }

    static void viewProfile(Employee emp) {
        System.out.println("\n===== MY PROFILE =====");
        System.out.println("ID: " + emp.id);
        System.out.println("Name: " + emp.name);
        System.out.println("Monthly Salary: " + emp.monthlySalary);
        System.out.println("Days Present: " + emp.attendance);
    }

    static void calculateSalary(Employee emp) {

        int totalWorkingDays = 30;   // fixed
        double perDaySalary = emp.monthlySalary / totalWorkingDays;
        double finalSalary = perDaySalary * emp.attendance;

        System.out.println("\n===== SALARY DETAILS =====");
        System.out.println("Monthly Salary: " + emp.monthlySalary);
        System.out.println("Days Present: " + emp.attendance);
        System.out.println("Per Day Salary: " + perDaySalary);
        System.out.println("Final Salary: " + finalSalary);
    }
}