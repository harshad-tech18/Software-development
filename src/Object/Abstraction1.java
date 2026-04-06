package Object;
abstract class  A{
	abstract void ma() ;
}
abstract class B extends A{
	abstract void mb() ;
}

abstract class C extends B{
	abstract void mc() ;
}

class Info extends C{

	@Override
	void mc() {
		System.out.println("This is class A method");
	}

	@Override
	void mb() {
		System.out.println("This is class B method");
		
	}

	@Override
	void ma() {
		System.out.println("This is class C method");
		
	}
	
}

public class Abstraction1 {

	public static void main(String[] args) {
		Info i=new Info();
		
		i.ma();
		i.mb();
		i.mc();

	}

}