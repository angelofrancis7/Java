import java.util.Scanner;

class Employee {

    int empId;
    String empName;
    double salary;
    double allowance;
    Employee(int id, String name) {
        empId = id;
        empName = name;
        salary = 0;
        allowance = 0;
    }

    Employee(int id, String name, double sal) {
        empId = id;
        empName = name;
        salary = sal;
        allowance = 0;
    }

    Employee(int id, String name, double sal, double allow) {
        empId = id;
        empName = name;
        salary = sal;
        allowance = allow;
    }

    void display() {
        System.out.println("\nEmployee Details");
        System.out.println("Employee ID: " + empId);
        System.out.println("Employee Name: " + empName);
        System.out.println("Salary: " + salary);
        System.out.println("Allowance: " + allowance);
        System.out.println("Total Salary: " + (salary + allowance));
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int choice;

        do {
            System.out.println("\n--- EMPLOYEE MENU ---");
            System.out.println("1. Employee ID and Name");
            System.out.println("2. ID, Name and Salary");
            System.out.println("3. ID, Name, Salary and Allowance");
            System.out.println("4. Exit");

            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            switch (choice) {

                case 1:
                    System.out.print("Enter Employee ID: ");
                    int id1 = sc.nextInt();

                    System.out.print("Enter Employee Name: ");
                    String name1 = sc.next();

                    Employee e1 = new Employee(id1, name1);
                    e1.display();
                    break;

                case 2:
                    System.out.print("Enter Employee ID: ");
                    int id2 = sc.nextInt();

                    System.out.print("Enter Employee Name: ");
                    String name2 = sc.next();

                    System.out.print("Enter Salary: ");
                    double sal = sc.nextDouble();

                    Employee e2 = new Employee(id2, name2, sal);
                    e2.display();
                    break;

                case 3:
                    System.out.print("Enter Employee ID: ");
                    int id3 = sc.nextInt();

                    System.out.print("Enter Employee Name: ");
                    String name3 = sc.next();

                    System.out.print("Enter Salary: ");
                    double salary = sc.nextDouble();

                    System.out.print("Enter Allowance: ");
                    double allow = sc.nextDouble();

                    Employee e3 = new Employee(id3, name3, salary, allow);
                    e3.display();
                    break;

                case 4:
                    System.out.println("Exiting program...");
                    break;

                default:
                    System.out.println("Invalid choice!");
            }

        } while (choice != 4);

        sc.close();
    }
}
