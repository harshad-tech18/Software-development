package Object;
abstract class post{
	static int nooflikes=1000;
	void disp() {
		System.out.println("This is disp method for class post");
	}
	abstract void show(int postId,String postName);
}
class pInfo extends post{
	@Override
	void show(int postId,String postName) {
		System.out.println(postId+""+postName);
	}
}

public class Abstraction {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		pInfo p1=new pInfo();
		p1.disp();
		p1.show(101,"java is secure");
		System.out.println(pInfo.nooflikes);

	}

}
