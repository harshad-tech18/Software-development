
public class InsertionSortDemo {

	public static void sort (int a[]) {
		int n=a.length;
		for(int i=1;i<n;i++) {
			int temp=a[i];
			int j=i-1;
			
			while(j>0 && a[j]>temp) {
				a[j+1]=a[j];
				j--;
				
			}
			a[j+1]=temp;
		}
		
		
		
		
	}
		
		public static void main(String[] args) {
			int arr[]= {7,6,3,5,1};
			System.out.println("Before sorting");
			for(int x:arr) {
				System.out.println(x+" ");
			}
			System.out.println();
			sort(arr);
			System.out.println("After soritng");
			for(int x:arr){
				System.out.print(x+" ");
		}		
	}

}
