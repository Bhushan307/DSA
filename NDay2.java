//Move all zero to end 
/*class NDay2{
	public static void main(String[] args){
		int arr[] = {0, 1, 0, 3, 12};
		
		int j =0;++
		for(int i=0;i<arr.length;i++){
			if(arr[i] > 0){
				int temp = arr[i];
				arr[i] = arr[j];
				arr[j] = temp;
				j++;
			}
		}
		for(int i=0;i<arr.length;i++){
			System.out.print(arr[i]+" ");
		}
	}
}*/

/*class NDay2{
	public static void moveZeroToEnd(int arr[]){
		int j=0;
		for(int i=0;i<arr.length;i++){
			if(arr[i] != 0){
				int temp = arr[i];
				arr[i] = arr[j];
				arr[j] = temp;
				j++;
			}
		}
		for(int i=0;i<arr.length;i++){
			System.out.print(arr[i]+" ");
		}
	}
	public static void main(String[] args){
		int arr[] = {0, -2, 0, 5, -1};
		moveZeroToEnd(arr);
	}
}
*/

//Find missing number in array
/*class NDay2{
	public static void findMissingNumber(int arr[]){
		int n = arr.length+1;
		int Total = n*(n+1)/2;
		int actual =0;
		for(int i=0;i<arr.length;i++){
			actual += arr[i];
		}
		int expected = Total - actual;
		System.out.println(expected);
	}
	public static void main(String[] args){
		int arr[] = {1, 2, 4, 5, 6, 7, 8, 9, 10};
		findMissingNumber(arr);
	}
}*/

//Find Duplicate in Array
/*class NDay2{
	public static void findDuplicate(int arr[]){
		for(int i=0;i<arr.length;i++){
			for(int j=i+1;j<arr.length;j++){
				if(arr[i] == arr[j]){
					System.out.println(arr[i]);
					
				}
			}
		}
	}
	public static void main(String[] args){
		int arr[] = {1, 3, 4, 3, 5, 6, 1, 3};
		findDuplicate(arr);
	}
}
*/

//Merge two sorted array
/*import java.util.*;
class NDay2{
	public static void main(String[] args){
		int arr1[] = {1, 3, 5, 7};
		int arr2[] = {2, 4, 6, 8};
		
		int arr[] = new int[arr1.length+arr2.length];
		
		for(int i=0;i<arr1.length;i++){
			arr[i] = arr1[i];
		}
		for(int i=0;i<arr2.length;i++){
			arr[arr1.length+i] =arr2[i]; 
		}
		
		Arrays.sort(arr);
		for(int i=0;i<arr.length;i++){
			System.out.print(arr[i]+" ");
		}
	}
}*/



//Find Leaders in an Array
class NDay2{
	public static void main(String[] args){
		int arr[]={16,17,4,3,5,2};
		
		int leader = arr[arr.length-1];
		System.out.println(leader);

		for(int i = arr.length-2; i >= 0; i--) {
			if(arr[i] >= leader) {
				leader = arr[i];
				System.out.println(leader);
			}
		}
	}
}
