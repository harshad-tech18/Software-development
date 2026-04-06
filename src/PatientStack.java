import java.util.Scanner;


class PatientStack {

    String[] name;
    int[] age;
    String[] disease;

    int top;
    int size;

    // Constructor
    PatientStack(int size) {
        this.size = size;
        name = new String[size];
        age = new int[size];
        disease = new String[size];
        top = -1;
    }

    // PUSH operation
    void push(String pname, int page, String pdisease) {
        if (top == size - 1) {
            System.out.println("Stack Overflow! Cannot add patient.");
        } else {
            top++;
            name[top] = pname;
            age[top] = page;
            disease[top] = pdisease;
            System.out.println("Patient added: " + pname);
        }
    }

    // POP operation
    void pop() {
        if (top == -1) {
            System.out.println("Stack Underflow! No patient to remove.");
        } else {
            System.out.println("Removed Patient: " + name[top]);
            top--;
        }
    }

    // PEEK operation
    void peek() {
        if (top == -1) {
            System.out.println("No patients in stack.");
        } else {
            System.out.println("Latest Patient Details:");
            System.out.println("Name: " + name[top]);
            System.out.println("Age: " + age[top]);
            System.out.println("Disease: " + disease[top]);
        }
    }

    // DISPLAY operation
    void display() {
        if (top == -1) {
            System.out.println("No patients to display.");
        } else {
            System.out.println("\nPatients in stack:");
            for (int i = top; i >= 0; i--) {
                System.out.println("---------------------");
                System.out.println("Name: " + name[i]);
                System.out.println("Age: " + age[i]);
                System.out.println("Disease: " + disease[i]);
            }
        }
    }
}


public class PatientManagementStack {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter stack size: ");
        int size = sc.nextInt();
        sc.nextLine(); // clear buffer

        PatientStack ps = new PatientStack(size);
        int choice;

        while (true) {
            System.out.println("\n--- Patient Management Menu ---");
            System.out.println("1. Add Patient");
            System.out.println("2. Remove Patient");
            System.out.println("3. View Latest Patient");
            System.out.println("4. Display All Patients");
            System.out.println("5. Exit");
            System.out.print("Enter choice: ");

            choice = sc.nextInt();
            sc.nextLine(); // clear buffer

            switch (choice) {

                case 1:
                    System.out.print("Enter patient name: ");
                    String name = sc.nextLine();

                    System.out.print("Enter age: ");
                    int age = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Enter disease: ");
                    String disease = sc.nextLine();

                    ps.push(name, age, disease);
                    break;

                case 2:
                    ps.pop();
                    break;

                case 3:
                    ps.peek();
                    break;

                case 4:
                    ps.display();
                    break;

                case 5:
                    System.out.println("Exiting program...");
                    sc.close();
                    return;

                default:
                    System.out.println("Invalid choice! Try again.");
            }
        }
    }
}