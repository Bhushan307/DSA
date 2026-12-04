//Find the Second Largest Element in an Array
/*class NDay1{
	public static int secondLarget(int arr[],int max,int sec_max){
		for(int i=0;i<arr.length;i++){
			if(arr[i] >max){
			sec_max = max;
			max = arr[i];
			}else if(arr[i] > sec_max && arr[i] != max){
				sec_max = arr[i];
			}
		}
		return sec_max;
	} 
	public static void main(String[] args){
		int[] arr = {12, 35, 1, 10, 34, 1};
		int max = arr[0];
		int sec_max = 0;
		int result = secondLarget(arr,max,sec_max);
		System.out.println(result);
	}
}*/

//Rotate an Array by K Positions
/*class NDay1{
	public static void rotateArray(int arr[],int k){
		int n = arr.length;
		for(int j=0;j<k;j++){
			int last = arr[n-1];
			for(int i=n-1;i>0;i--){
				arr[i] = arr[i-1];
			}
			arr[0] = last;
		}
		 for (int i = 0; i < n; i++) {
            System.out.print(arr[i] + " ");
        }
		
	}
	public static void main(String[] args){
		int arr[]={1,2,3,4,5,6,7};
		int k=3;
		rotateArray(arr,k);
		
	}
}*/

//Find All Pairs with Given Sum
/*class NDay1{
	
	public static void allpairs(int arr[], int target){
		for(int i=0;i<arr.length;i++){
			for(int j=i+1;j<arr.length;j++){
				if(arr[i]+arr[j] == target){
				System.out.println("("+arr[i] +","+arr[j]+")" );
				}
			}
		}
	}
	public static void main(String[] args){
		int arr[]={1,5,3,2,4};
		int target=6;
		allpairs(arr,target);
	}
}*/

//Kadane's Algorithm — Maximum Subarray Sum
class NDay1{
	public static void main(String[] args){
		int arr[] = {-2, 1, -3, 4, -1, 2, 1, -5, 4};
		int  sum = 0 ;
		int max =0;
		
		for(int i=0;i<arr.length;i++){
			if(sum < 0){
				sum = 0;
			}
			sum = Math.max(arr[i]+ sum, sum);
			max = Math.max(sum, max);
		
		}
		System.out.println(max);
	}
	
}