class Company{
	String cName="Delloitte";
}
class Employees extends Company{
	String empName="Jhon smith";
}
class Departments extends Employees{
	String deptName="HR";
}

class Admin extends Departments{
	int noofHead=10;
}
class Info extends Company{
	String email="Delottie@gmail.com";
	String address="Pawai Mumbai";
}
public class Hybrid_inheitance {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Admin a1=new Admin();
		System.out.println(a1.cName+" "+a1.deptName+" "+a1.empName+" "+a1.noofHead);
		
		Info i1=new Info();
		System.out.println(i1.address+" "+i1.email);


	}

}
