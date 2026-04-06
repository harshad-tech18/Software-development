
import java.util.Scanner;
public class MonthlySalesAnalysis {
		// TODO Auto-generated method stub
		
		public static void main(String[] args) { 
			Scanner sc = new Scanner(System.in); 
			// Step 1: Create array for 30 days 
			int[] sales = new int[30]; 
			int total = 0; 
			 
			        // Step 2: Take input 
			        System.out.println("Enter daily sales for 30 days:"); 
			        for (int i = 0; i < sales.length; i++) { 
			            sales[i] = sc.nextInt(); 
			            total += sales[i]; 
			        } 
			 
			        // Step 3: Calculate average 
			        double average = (double) total / sales.length; 
			 
			        // Step 4: Find max and min 
			        int max = sales[0]; 
			        int min = sales[0]; 
			 
			        for (int i = 1; i < sales.length; i++) { 
			            if (sales[i] > max) 
			                max = sales[i]; 
			            if (sales[i] < min) 
			                min = sales[i]; 
			        } 
			 
			        // Step 5: Output results 
			        System.out.println("Total Monthly Sales: " + total); 
			        System.out.println("Average Daily Sales: " + average); 
			        System.out.println("Highest Sales in a Day: " + max); 
			        System.out.println("Lowest Sales in a Day: " + min); 
			    } 
			}

	


