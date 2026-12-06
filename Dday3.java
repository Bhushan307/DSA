//Day 3 – Q11: Check if Array is Sorted and Rotated
/*
class Dday3{
	public static boolean isSortedAndRotated(int arr[]){
		int count = 0;
		int n = arr.length;
		
		if(n<=1){
			return true;
		}
		for(int i=0;i<n;i++){
			if(arr[i]>arr[(i+1)%n]){
				count++;
			}
		}
		return count <= 1;
	}
	public static void main (String[] args){
		int[] arr = {3, 1, 2};
		System.out.println(isSortedAndRotated(arr));
	}
}
*/

//Day 3 – Q12: Subarray with Given Sum (Non-negative)

/*class Dday3{
	public static void findSubarray(int arr[], int target){
		for(int i=0;i<arr.length;i++){
			int sum  = 0 ;
			for(int j=i;j<arr.length;j++){
				sum = sum +arr[j];
				
				if(sum == target){
					
					for(int k=i; k<=j;k++){
						System.out.print(arr[k]+" ");
					}
					return;
				}
			}
		}
		 System.out.println("Subarray not found");
	}
	public static void main(String[] args){
		int[] arr = {1, 4, 20, 3, 10, 5};
		int target = 33;
		findSubarray(arr,target);
	}
}
*/

//Day 3 – Q13: Product of Array Except Self
/*class Dday3{
	public static int[] productExceptSelf(int arr[]){
		int result[] = new int[arr.length];
		for(int i=0;i<arr.length;i++){
			int product = 1;
			for(int j=0;j<arr.length;j++){
				if(i != j){
					product = product * arr[j];
				}
			}	
			result[i] = product;
		}
		return result;
	}
	public static void main(String[] args){
		int[] arr = {1, 2, 3, 4};
		int result[] = productExceptSelf(arr);
		
		for(int i = 0; i < result.length; i++) {
            System.out.print(result[i] + " ");
        }
	}
}
*/

/*Day 3 – Q14: 3-Sum Problem
Infosys / Flipkart
Problem: Find all unique triplets in an array such that:
class Dday3{
	public static void threeSum(int arr[]){
		for(int i=0;i<arr.length;i++){
			for(int j=i+1;j<arr.length;j++){
				for(int k=j+1;k<arr.length;k++){
					if(arr[i]+arr[j]+arr[k]==0){
						System.out.println("("+arr[i]+" , "+arr[j]+" , "+arr[k]+")");
					}
				}
			}
		}
	}
	public static void main(String[] args){
		int[] arr = {-1, 0, 1, 2, -1, -4};
		threeSum(arr);
	}
}
*/
import java.util.Arrays;
/*
class Dday3 {
    public static void threeSum(int arr[]) {
        Arrays.sort(arr);
        for (int i = 0; i < arr.length - 2; i++) {
            // Skip duplicate elements
            if (i > 0 && arr[i] == arr[i - 1]) {
                continue;
            }
            for (int j = i + 1; j < arr.length - 1; j++) {
                if (j > i + 1 && arr[j] == arr[j - 1]) {
                    continue;
                }
                for (int k = j + 1; k < arr.length; k++) {
                    if (k > j + 1 && arr[k] == arr[k - 1]) {
                        continue;
                    }
                    if (arr[i] + arr[j] + arr[k] == 0) {
                        System.out.println(
                            "(" + arr[i] + ", " + arr[j] + ", " + arr[k] + ")"
                        );
                    }
                }
            }
        }
    }
    public static void main(String[] args) {
        int[] arr = {-1, 0, 1, 2, -1, -4};
        threeSum(arr);
    }
}
*/

//Day 3 – Q15: Maximum Product Subarray
class Dday3 {
    public static int maximumProductSubarray(int arr[]) {
        int maxProd = arr[0];
        int minProd = arr[0];
        int result = arr[0];
        for (int i = 1; i < arr.length; i++) {
            // Negative number can change max into min
            if (arr[i] < 0) {
                int temp = maxProd;
                maxProd = minProd;
                minProd = temp;
            }
            maxProd = Math.max(arr[i], maxProd * arr[i]);
            minProd = Math.min(arr[i], minProd * arr[i]);
            result = Math.max(result, maxProd);
        }
        return result;
    }
    public static void main(String[] args) {

        int arr[] = {2, 3, -2, 4};

        System.out.println(maximumProductSubarray(arr));
    }
}