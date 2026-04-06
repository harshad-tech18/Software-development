package Array;

public class MaxMin {

	    public static void main(String[] args) {

	        int arr[] = {10, 5, 20, 8, 25, 3};

	        int max = arr[0];  // assume first element is max
	        int min = arr[0];  // assume first element is min

	        for(int i = 1; i < arr.length; i++) {
	            if(arr[i] > max) {
	                max = arr[i];   // update max
	            }
	            if(arr[i] < min) {
	                min = arr[i];   // update min
	            }
	        }

	        System.out.println("Maximum element: " + max);
	        System.out.println("Minimum element: " + min);
	    }
	}
