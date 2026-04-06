

public class calulator {

			int sum(int a, int b) {
				return a+b;		
			}
			int sub (int a, int b) {
				return a-b;
				
			}
			int mul (int a, int b) {
				return a*b;
			}
			int Div (int a, int b) {
				return a/b;
			}
			int mod  (int a, int b) {
				return a%b;
			}
			
				
			
			public static void main(String[] args) {
				calulator c1=new calulator();
			
				System.out.println("Addition :"+c1.sum(10,5));
				System.out.println("subtraction:"+c1.sub(10,5));
				System.out.println("Multiplication :"+c1.mul(10,5));
				System.out.println("Division :"+c1. Div(10,5));
				System.out.println("Modulo :"+c1.mod(10,5));

	}

}
