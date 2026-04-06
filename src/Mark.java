import java.util.Scanner;

public class Mark {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("enter studnet name");
		
		String sname=sc.next();
		System.out.println("enter m1 marks ");
		int m1=sc.nextInt();
		System.out.println("enter m2 marks");
		int m2=sc.nextInt();
		System.out.println("enter m3 marks");
		int m3=sc.nextInt();
		
		 int total=m1+m2+m3;
		 System.out.println(total);
		
		double avg=total/3;
		
		System.out.println("Student name:"+sname+"\nTotal marks:"+total+"\nAverage:"+avg);
		
		if(avg>=90) {
			System.out.println("A+ grade");
		}
		else if(avg>=75) {
			System.out.println("A grade");
		
		}else if(avg>=60) {
			System.out.println("b grade");
		}else if(avg>=50) {
			System.out.println("c grade");
		}else if (avg>=35) {
			System.out.println("D grade");
		}else {
			System.out.println("You are fail");
		}
			
		
			
		

	}

}