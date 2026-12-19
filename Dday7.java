//Q1.find second largest
/*class Dday7{
	public static int findSecMax(int arr[]){
		int max = Integer.MIN_VALUE;
		int secMax = Integer.MIN_VALUE;
		for(int i=0;i<arr.length;i++){
			if(arr[i] > max){
				secMax = max;
				max = arr[i];
			}else if(arr[i] > secMax  && arr[i] != max){
				secMax = arr[i];
			}
		}
		return secMax;
	}
	public static void main(String[] args){
		int arr[] = {12, 35, 1, 10, 34, 1};
		System.out.println(findSecMax(arr));
	}
}*/

//Q.2Rotate an Array by K Positions
/*class Dday7{
	public static void rotateArray(int arr[],int k){
		int n = arr.length;
		
		for(int j=0;j<k;j++){//1,2,3
			int last = arr[n-1];//last = 7
			
			for(int i=n-1;i>0;i--){//arr[6] = 6,arr[5]=5,arr[4]=4,arr[3]=3,arr[2]=2,arr[1]=1
				arr[i] = arr[i-1];
			}
			arr[0]=last; //arr[o]         
		}
		for(int i=0;i<n;i++){
			System.out.print(arr[i]+" ");
		}
	}
	public static void main (String[] args){
		int arr[] = {1,2,3,4,5,6,7};
		int k = 3;
		rotateArray(arr,k);
	}
}
*/

/*class Dday7{
	public static void reverse(int arr[] , int start , int end){
		while(start<end){
			int temp = arr[start];
			arr[start] = arr[end];
			arr[end] = temp;
			start++;
			end--;
		}
	}
	public static void main rotateArray(int arr[] , int k){
		
	}
	public static void main (String[] args){
		int arr[] = {1,2,3,4,5,6,7};
		int k = 3;
		int start = 0
		int end  =  arr.length;
	}
}
*/

//Q3.Find All Pairs with Given Sum
/*class Dday7{
	public static void  pairSum(int arr[],int k){
		for(int i=0;i<arr.length;i++){
			for(int j=i+1;j<arr.length;j++){
				if(arr[i]+arr[j] == k){
					System.out.println(arr[i]+","+arr[j]);
				}
			}
		}
	}
	public static void main(String[] args){
	int arr[] = {2, 4, 3, 5, 7, 8, 1};
	int k = 9;
	pairSum(arr,k);
	}
}*/

//Q.4 Kadane's Algorithm — Maximum Subarray Sum
/*class Dday7{
	public static int maxSubArrSum(int arr[]){
		int max = arr[0];
		int sum = arr[0];

		for(int i=0;i<arr.length;i++){
			if(sum < 0){
			sum = 0;
		}
		sum = Math.max(arr[i]+sum, arr[i]);
		max = Math.max(sum , max);
		}
		return max;
	}
	public static void main(String[] args){
		int arr[] = {-2,1,-3,4,-1,2,1,-5,4};
		System.out.println(maxSubArrSum(arr));
	}
}*/

//Q.5. Move All Zeros to End
class Dday7{
	public static void  moveZeroToEnd(int arr[]){
		int j =arr[0];
		for(int i=0;i<arr.length;i++){
			if(arr[i] != 0){
				int temp = arr[i];
				arr[i] = arr[j];
				arr[j] = temp;
				j++;
			}
		}
		for(int i=0;i<arr.length;i++){
			System.out.print(arr[i]+" , ");
		}
	}
	public static void main(String[] args){
		int arr[] = {0, 1, 0, 3, 12};
		moveZeroToEnd(arr);
	}
}