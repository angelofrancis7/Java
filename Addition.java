import java.util.Scanner;

class Addition {

    int add(int a, int b) {
        return a + b;
    }

    int add(int a, int b, int c) {
        return a + b + c;
    }

    double add(double a, double b) {
        return a + b;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Addition obj = new Addition();

        int choice;

        do {
            System.out.println("\nADDITION MENU");
            System.out.println("1. Add two integers");
            System.out.println("2. Add three integers");
            System.out.println("3. Add two double values");
            System.out.println("4. Exit");

            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            switch (choice) {

                case 1:
                    System.out.print("Enter two integers: ");
                    int a = sc.nextInt();
                    int b = sc.nextInt();
                    System.out.println("Sum = " + obj.add(a, b));
                    break;

                case 2:
                    System.out.print("Enter three integers: ");
                    int x = sc.nextInt();
                    int y = sc.nextInt();
                    int z = sc.nextInt();
                    System.out.println("Sum = " + obj.add(x, y, z));
                    break;

                case 3:
                    System.out.print("Enter two double values: ");
                    double p = sc.nextDouble();
                    double q = sc.nextDouble();
                    System.out.println("Sum = " + obj.add(p, q));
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
