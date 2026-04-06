package Search;

public class LinearSearch {
	static int search(int a[],int key) {
		for(int i=0;i<a.length;i++) {
			if(a[i]==key) {
				return i;
			}
		}
		return -1;
	}

	public static void main(String[] args) {
		int arr[]= {10,20,30,40,5,6};
		int key=30;
		int result=search(arr,key);
		
		
		if(result!=-1) {
			System.out.println("element found at index "+result);
			}else {
				System.out.println("element not found");
			}
	}

}
