class Vehicle{
	void speed(int s) {
		System.out.println("Vehicle speed:"+s);
	}
}
class Maruti extends Vehicle{
	void speed(int s) {
		super.speed(120);
		System.out.println("Maruti speed:"+s);
	}
}
class Bus extends Maruti{
	void speed(int s) {
		super.speed(100);
		System.out.println("Bus speed:"+s);
	}
}
class ByCycle extends Bus{
	void speed(int s) {
		super.speed(90);
		System.out.println("ByCycle speed:"+s);
	}
}
public class Heirarchical_Inheitance {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		ByCycle b1=new ByCycle();
		b1.speed(85);
		

	}

}
