//Second largest
/*class Dday1{
	public static int findSecondLargest(int arr[],int max, int sec_max){
		for(int i=0;i<arr.length;i++){
			if(arr[i]>max){
				sec_max = max;
				max = arr[i];
			}else if(arr[i]>sec_max && arr[i] != max){
				sec_max = arr[i];
			}
		}
		return sec_max;
	}
	public static void main(String[] args){
		int[] arr = {12, 35, 1, 10, 34, 1};
		int max =Integer.MIN_VALUE;
		int sec_max = Integer.MIN_VALUE;
		int result = findSecondLargest(arr,max,sec_max);
		System.out.println(result);
	}
}
*/

//Q2. Rotate an Array by K Positions
/*class Dday1{
	public static void rotateArray(int arr[],int k){
		int n = arr.length;
		for(int j=0;j<k;j++){
			int last = arr[n-1];
			for(int i = n-1;i>0;i--){
				arr[i] = arr[i-1];
			}
			arr[0] = last;
		}
		for(int i=0;i<n;i++){
			System.out.print(arr[i]+" ");
		}
	}
	public static void main(String[] args){
		int[] arr = {1, 2, 3, 4, 5, 6, 7};
		int k = 3;
		rotateArray(arr,k);
	}
}*/

/*class Dday1 {
    public static void rotateArray(int arr[], int k) {
        int n = arr.length;
        if (n == 0) {
            return;
        }
        k = k % n;
        // Step 1: Reverse entire array
        reverse(arr, 0, n - 1);
        // Step 2: Reverse first k elements
        reverse(arr, 0, k - 1);
        // Step 3: Reverse remaining elements
        reverse(arr, k, n - 1);
    }
    public static void reverse(int arr[], int start, int end) {
        while (start < end) {

            int temp = arr[start];
            arr[start] = arr[end];
            arr[end] = temp;
            start++;
            end--;
        }
    }
    public static void main(String[] args) {
        int arr[] = {1, 2, 3, 4, 5, 6, 7};
        int k = 3;
        rotateArray(arr, k);
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + " ");
        }
    }
}
*/

//Q3. Find All Pairs with Given Sum
/*class Dday1{
	public static void AllPairs(int arr[],int target){
		for(int i=0;i<arr.length;i++){
			for(int j=i+1;j<arr.length;j++){
				if(arr[i]+arr[j] == target){
					System.out.println("("+arr[i] +" , "+arr[j]+")");
					break;
				}
			}
		}
	}
	public static void main(String[] args){
		int[] arr = {1, 5, 3, 2, 4};
		int target = 6;
		AllPairs(arr,target);
	}
}

*/

//Q4. Kadane's Algorithm – Maximum Subarray Sum
/*class Dday1{
	public static void maximumSubarray(int arr[], int max, int sum){
		for(int i=1;i<arr.length;i++){
			if(sum < 0 ){
				sum = 0 ;
			}
			sum = Math.max(arr[i]+sum, arr[i]);
			max = Math.max(sum,max);
		}
		System.out.println(max);
	}
	public static void main(String[] args){
		int[] arr = {-2, 1, -3, 4, -1, 2, 1, -5, 4};
		int max  = arr[0];
		int sum  = arr[0];
		maximumSubarray(arr,max,sum);
	}
}*/

//Q5. Move All Zeros to End
class Dday1{
	public static void main(String[] args){
		int[] arr = {0, 1, 0, 3, 12};
		int j=0;
		for(int i=0;i<arr.length;i++){
			if(arr[i] != 0){
				int temp = arr[i];
				arr[i]=arr[j];
				arr[j] =temp;
				j++;
			}
		}
		for(int i=0;i<arr.length;i++){
			System.out.print(arr[i]+" ");
		}
	}
}