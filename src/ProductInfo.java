
public class ProductInfo {
	
  //	instance variable
	String pName="speakers";
	
  //	static variable
	static String orderDate="10feb2026";
	
	void disp() {
   //  	 local variable
		int prise=4000,quantity=2;
		System.out.println("Product prise:"+prise+"\nProduct quantity: "+quantity);
	}

	public static void main(String[] args) {
		ProductInfo p1=new ProductInfo();
		System.out.println("product name:"+p1.pName);
		System.out.println("product date:"+p1.orderDate);
		p1.disp();
	}

}
