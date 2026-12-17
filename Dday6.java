/*
Day 6 – Q26
Maximum Circular Subarray Sum

Array ke circular arrangement mein maximum subarray sum find karna hai.
- Input: arr = [8, -8, 9, -9, 10, -11, 12]
- Expected Output: 22
*/
/*
class Dday6{
	public static int maxCirculerSubArrSum(int arr[]){
		int n = arr.length;
		if(n ==0){
			return 0;
		}
		int totalSum = 0;
		int maxEnding = arr[0];
		int maxSum = arr[0];
		int minEnding = arr[0];
		int minSum = arr[0];
		totalSum = arr[0];
		
		for(int i=1;i<n;i++){
			totalSum=totalSum+arr[i];
			//max Sum using kadane 
			maxEnding = Math.max(arr[i],maxEnding+arr[i]);
			maxSum = Math.max(maxSum,maxEnding);
			//Min Subarray
			minEnding = Math.min(arr[i],minEnding+arr[i]);
			minSum=Math.min(minSum,minEnding);
		}
		//All elements are negative
		if(maxSum < 0){
			return maxSum;
		}
		int circularSum = totalSum-minSum;
		
		return Math.max(maxSum,circularSum);
	}
	public static void main(String[] args){
		int arr[] = {8,-8,9,-9,10,-11,12};
		System.out.println(maxCirculerSubArrSum(arr));
	}
}
*/
/*
Q27: Median of Two Sorted Arrays
Problem: Given two sorted arrays, find their median.
*/
/*import java.util.*;
class Dday6{
	public static double findMedian(int nums1[], int nums2[]){
		int nums[] = new int[nums1.length+nums2.length];
		for(int i=0;i<nums1.length;i++){
			nums[i] = nums1[i];
		}
		for(int i=0;i<nums2.length;i++){
			nums[nums1.length+i] =nums2[i];
		}
		Arrays.sort(nums);
		
		int n = nums.length;
		
		if(n%2 == 1){
			return nums[n/2];
		}else{
			return (nums[n/2-1]+nums[n/2]) /2.0;
		}
	}
	public static void main(String[] args){
		int nums1[] = {1, 3};
		int nums2[] = {2};
		System.out.println(findMedian(nums1,nums2));
	}
}
*/

/*
Day 6 – Q28: Find Frequency of Each Element in Sorted Array
Problem: Given a sorted array, find the frequency (count) of each distinct element.
*/
/*class Dday6{
	public static void findFreqOfElemen(int arr[]){
		for(int i=0;i<arr.length;i++){
			//skip duplicate
			if(i>0 && arr[i] == arr[i-1]){
				continue;
			}
			int count =0;
			for(int j=i;j<arr.length;j++){
				if(arr[i] == arr[j]){
					count++;
				}
			}
			System.out.println(arr[i]+" :"+count);
		}
	}
	public static void main (String[] args){
		int arr[] = {1, 1, 2, 2, 2, 3};
		findFreqOfElemen(arr);
	}
}
*/
/*
Q29: Next Permutation
Problem: Given an array of integers, rearrange it into
the next lexicographically greater permutation.
*/

/*Q30: Smallest Subarray with Sum Greater than X*/
class Dday6{
	public static int findSmallestSum(int arr[],int x){
		int start  = 0 ;
		int sum =0;
		int minLength = Integer.MAX_VALUE;
		
		for(int end = 0;end<arr.length;end++){
			//expand window
			sum = sum +arr[end];
			//shrink window while sum > x
			while(sum >x){
				int length = end - start +1;
				minLength = Math.min(minLength,length);
				
				sum -=arr[start];
				start++;
			}
		}
		return minLength == Integer.MAX_VALUE ? 0 : minLength;
	}
	public static void main(String[] args){
		int arr[] = {1,4,45,6,0,19};
		int x = 51;
		System.out.println(findSmallestSum(arr,x));
	}
}
