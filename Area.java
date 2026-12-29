import java.util.Scanner;

class Area {
    double calculate(double r) {
        return 3.14 * r * r;
    }
    int calculate(int l, int b) {
        return l * b;
    }
    int calculate(int s) {
        return s * s;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Area obj = new Area();

        int choice;

        do {
            System.out.println("\n--- AREA CALCULATION ---");
            System.out.println("1. Area of Circle");
            System.out.println("2. Area of Rectangle");
            System.out.println("3. Area of Square");
            System.out.println("4. Exit");

            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            switch (choice) {

                case 1:
                    System.out.print("Enter radius: ");
                    double r = sc.nextDouble();
                    System.out.println("Area of Circle = " + obj.calculate(r));
                    break;

                case 2:
                    System.out.print("Enter length and breadth: ");
                    int l = sc.nextInt();
                    int b = sc.nextInt();
                    System.out.println("Area of Rectangle = " + obj.calculate(l, b));
                    break;

                case 3:
                    System.out.print("Enter side: ");
                    int s = sc.nextInt();
                    System.out.println("Area of Square = " + obj.calculate(s));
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
