import java.util.Scanner;

public class Practisearray2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Scanner sc = new Scanner(System.in); 
		 
        int size = 5;               // fixed size array 
        int[] arr = new int[size]; 
        int count = 0;              // number of elements 
        int choice; 
 
        do { 
            System.out.println("\n----- ARRAY MENU -----"); 
            System.out.println("1. Insert"); 
            System.out.println("2. Display"); 
            System.out.println("3. Update"); 
            System.out.println("4. Delete"); 
            System.out.println("5. Exit"); 
            System.out.print("Enter your choice: "); 
 
            choice = sc.nextInt(); 
 
            switch (choice) { 
 
                case 1: // INSERT 
                    if (count == size) { 
                        System.out.println("Array Overflow! Cannot insert."); 
                    } else { 
                        System.out.print("Enter element to insert: "); 
                        arr[count] = sc.nextInt(); 
                        count++; 
                        System.out.println("Element inserted successfully."); 
                    } 
                    break; 
 
                case 2: // DISPLAY 
                    if (count == 0) { 
                        System.out.println("Array is empty."); 
                    } else { 
                        System.out.print("Array elements: "); 
                        for (int i = 0; i < count; i++) { 
                            System.out.print(arr[i] + " "); 
                        } 
                        System.out.println(); 
                    } 
                    System.out.println("Press enter to continue");
                    sc.nextLine();
                    sc.nextLine();
                    
                    break; 
 
                case 3: // UPDATE 
                    if (count == 0) { 
                        System.out.println("Array is empty. Cannot update."); 
                    } else { 
                        System.out.print("Enter index to update (0 to " + (count - 1) + "): "); 
                        int index = sc.nextInt(); 
 
                        if (index >= 0 && index < count) { 
                            System.out.print("Enter new value: "); 
                            arr[index] = sc.nextInt(); 
                            System.out.println("Element updated successfully."); 
                        } else { 
                            System.out.println("Invalid index!"); 
                        } 
                    } 
                    break; 
 
                case 4: // DELETE 
                    if (count == 0) { 
                        System.out.println("Array Underflow! Nothing to delete."); 
                    } else { 
                        System.out.print("Enter index to delete (0 to " + (count - 1) + "): "); 
                        int index = sc.nextInt(); 
 
                        if (index >= 0 && index < count) { 
                            // shift elements left 
                            for (int i = index; i < count - 1; i++) { 
                                arr[i] = arr[i + 1]; 
                            } 
                            count--; 
                            System.out.println("Element deleted successfully."); 
                        } else { 
                            System.out.println("Invalid index!"); 
                        } 
                    } 
                    break; 
 
                case 5: 
                    System.out.println("Exiting program..."); 
                    break; 
 
                default: 
                    System.out.println("Invalid choice!"); 
            } 
 
} while (choice != 5); 
sc.close(); 
} 
} 
