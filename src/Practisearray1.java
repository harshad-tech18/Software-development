import java.util.Scanner;
public class Practisearray1 {
		
				
			public static void main(String[] args) {
				
				Scanner sc=new Scanner(System.in);
				
				System.out.println("Enter array size:");
				
				int n=sc.nextInt();
				
				int a[]=new  int[n];
				
				System.out.println("Enter elements:");
				
				for(int i=0;i<n;i++) {
					a[i]=sc.nextInt();
				}
				
				System.out.println("Array elemnts are");
				for(int i=0;i<n;i++) {
					System.out.print(a[i]+" ");
				}
				System.out.println();
				sc.close();
			}

         

	}


