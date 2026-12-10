/*Q21. Equilibrium Index of Array
Problem: Find the index where the sum of all elements on the left side is equal to the sum of all elements on the right side.
*/
/*class Dday5{
	public static int equilibriumIndex(int arr[]){
		int leftSum = 0;
		int totalSum = 0;
		
		// Step 1: Calculate total sum
        for (int i = 0; i < arr.length; i++) {
            totalSum += arr[i];
        }
		
		// Step 2: Find equilibrium index
		for(int i=0;i<arr.length;i++){
			 int rightSum = totalSum - leftSum - arr[i];
			 
			  if (leftSum == rightSum) {
        return i;
    }

    leftSum += arr[i];
		}
		return -1;
	}
	public static void main(String[] args){
		int[] arr = {-7, 1, 5, 2, -4, 3, 0};
		System.out.println(equilibriumIndex(arr));
	}
}
*/

/*Day 5 – Q22: Spiral Order Matrix Traversal
Problem: Given a 2D matrix, print all its elements in clockwise spiral order.
*/
/*class Dday5{
	public static void printSpiral(int arr[][]){
		int top =0;
		int bottom = arr.length-1;
		int left = 0;
		int right = arr[0].length-1;
		while (top <= bottom && left <= right){
			// 1. Left to Right
            for (int i = left; i <= right; i++) {
                System.out.print(arr[top][i] + " ");
            }
            top++;
			// 2. Top to Bottom
            for (int i = top; i <= bottom; i++) {
                System.out.print(arr[i][right] + " ");
            }
            right--;
			// 3. Right to Left
            if (top <= bottom) {
                for (int i = right; i >= left; i--) {
                    System.out.print(arr[bottom][i] + " ");
                }
                bottom--;
            }
			// 4. Bottom to Top
            if (left <= right) {
                for (int i = bottom; i >= top; i--) {
                    System.out.print(arr[i][left] + " ");
                }
                left++;
            }
		}
	}
	public static void main(String[] args){
		int arr[][] = {  {1, 2, 3},{4, 5, 6},{7, 8, 9}};
		printSpiral(arr);
	}
}
*/

/*Day 5 – Q23: Search in Rotated Sorted Array
Problem: Given a sorted array that has been rotated, find the index of the target element using binary search.
*/
/*class Dday5 {
    public static int search(int[] arr, int target) {
        int left = 0;
        int right = arr.length - 1;
        while (left <= right) {
            int mid = left + (right - left) / 2;
            if (arr[mid] == target) {
                return mid;
            }
            // Left half is sorted
            if (arr[left] <= arr[mid]) {
                if (target >= arr[left] && target < arr[mid]) {
                    right = mid - 1;
                } else {
                    left = mid + 1;
                }
            } 
            // Right half is sorted
            else {
                if (target > arr[mid] && target <= arr[right]) {
                    left = mid + 1;
                } else {
                    right = mid - 1;
                }
            }
        }
        return -1;
    }
    public static void main(String[] args) {
        int[] arr = {4, 5, 6, 7, 0, 1, 2};
        int target = 0;
        System.out.println(search(arr, target));
    }
}*/

/*
Day 5 – Question 24/25: Count Inversions in Array
Question: Count pairs (i, j) where i < j, but arr[i] > arr[j].
*/

/*class Dday5 {
    public static int countInversions(int[] arr) {
        int count = 0;
        for (int i = 0; i < arr.length; i++) {
            for (int j = i + 1; j < arr.length; j++) {

                if (arr[i] > arr[j]) {
                    count++;
                }
            }
        }
        return count;
    }
    public static void main(String[] args) {
        int[] arr = {7,2, 4, 1, 3, 5};
        System.out.println(countInversions(arr));
    }
}
*/


/*Day 5 – Question 25/25: Longest Consecutive Sequence
Question from your PDF: Find the length of the longest consecutive sequence in an unsorted array.
*/
import java.util.Arrays;
class Dday5 {
    public static int longestConsecutive(int[] nums) {
        if (nums.length == 0) {
            return 0;
        }
        Arrays.sort(nums);
        int count = 1;
        int maxCount = 1;
        for (int i = 1; i < nums.length; i++) {
            if (nums[i] == nums[i - 1]) {
                continue;
            }
            if (nums[i] == nums[i - 1] + 1) {
                count++;
            } else {
                count = 1;
            }
            maxCount = Math.max(maxCount, count);
        }
        return maxCount;
    }
    public static void main(String[] args) {
        int[] nums = {100, 4, 200, 1, 3, 2};
        System.out.println(longestConsecutive(nums));
    }
}
