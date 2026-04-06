
import java.util.Scanner;

public class Loops {

    public static void main(String[] args) {

        try (Scanner sc = new Scanner(System.in)) {

            System.out.print("Enter no1: ");
            int i = sc.nextInt();

            System.out.print("Enter no2: ");
            int j = sc.nextInt();

            int ch;

            do {
                System.out.println("\n--- Arithmetic Operations ---");
                System.out.println("1. Addition");
                System.out.println("2. Subtraction");
                System.out.println("3. Multiplication");
                System.out.println("4. Division");
                System.out.println("5. Exit");
                System.out.print("Enter your choice: ");

                ch = sc.nextInt();

                switch (ch) {
                    case 1:
                        System.out.println("Sum = " + (i + j));
                        break;

                    case 2:
                        System.out.println("Subtraction = " + (i - j));
                        break;

                    case 3:
                        System.out.println("Multiplication = " + (i * j));
                        break;

                    case 4:
                        if (j != 0) {
                            System.out.println("Division = " + (i / j));
                        } else {
                            System.out.println("Error: Division by zero");
                        }
                        break;

                    case 5:
                        System.out.println("Exit");
                        break;

                    default:
                        System.out.println("Invalid choice");
                }

            } while (ch != 5);
        }
    }
}