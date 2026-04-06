import java.util.Scanner;

public class Bank {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter Account number:");
		String accno=sc.next();
		System.out.println("Enter Account holder name: ");
		String Accholdername=sc.next();
		
		System.out.println("Enter balance:");
		
		int balance=sc.nextInt();
		System.out.println(accno+" "+Accholdername+" "+balance);

	}

}
