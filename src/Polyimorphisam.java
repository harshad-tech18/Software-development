class Person{
	void walk() {
		System.out.println("Person walking..");
	}
	
}
class AnimalInfo extends Person{
	void walk() {
		System.out.println("Animal walking..");
	}
}
class Bird extends Person{
	void walk() {
		System.out.println("Bird walking..");
	}
}
public class Polyimorphisam {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		//Dynamic  method dispatch
		Person p1,p2;
		p1=new AnimalInfo();
		p2=new  Bird();
		p1.walk();
		p2.walk();


	}

}
