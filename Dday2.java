//Find Missing Number in Array 1..N
/*class Dday2{
	public static void main(String[] args){
		int[] arr = {1, 2, 4, 6, 3, 7, 8};
		int n = 8;
		int t_n = n*(n+1)/2;
		int c_n = 0;
		for(int i=0;i<arr.length;i++){
			c_n = arr[i]+c_n;
		}
		int m_n = t_n - c_n;
		System.out.println("Missing number is   "+ m_n);
	}
}
*/

//Day 2 – Q7. Find Duplicate in Array
/*class Dday2{
	public static int findDuplicate(int arr[] ){
		for(int i=0;i<arr.length;i++){
			for(int j=i+1;j<arr.length;j++){
				if(arr[i] == arr[j]){
					return arr[i];
				}
			}
		}
		return -1;
	}
	public static void main(String[] args){
		int[] arr = {1, 3, 4, 2, 2};
		System.out.println(findDuplicate(arr));
	}
}*/

//Q8 – Merge Two Sorted Arrays
/*import java.util.*;
class Dday2{
	public static void main(String[] args){
		int[] arr1 = {1, 3, 5};
		int[] arr2 = {2, 4, 6};
		
		int arr[] = new int [arr1.length + arr2.length];
		
		for(int i=0;i<arr1.length;i++){
			arr[i]  = arr1[i];
		}
		for(int i=0;i<arr2.length;i++){
			arr[arr1.length+ i] = arr2[i];
		}
		
		Arrays.sort(arr);
		
		for(int i=0;i<arr.length;i++){
			System.out.print(arr[i] + " ");
		}
	}
}
*/
/*class Dday2 {
    public static int[] mergeArrays(int arr1[], int arr2[]) {
        int n = arr1.length;
        int m = arr2.length;
        int result[] = new int[n + m];
        int i = 0, j = 0, k = 0;
        // Compare both arrays
        while(i < n && j < m) {
            if(arr1[i] < arr2[j]) {
                result[k] = arr1[i];
                i++;
            }
            else {
                result[k] = arr2[j];
                j++;
            }
            k++;
        }
        // Copy remaining elements of arr1
        while(i < n) {
            result[k] = arr1[i];
            i++;
            k++;
        }
        // Copy remaining elements of arr2
        while(j < m) {
            result[k] = arr2[j];
            j++;
            k++;
        }
        return result;
    }
    public static void main(String[] args) {
        int arr1[] = {1, 3, 5};
        int arr2[] = {2, 4, 6};
        int result[] = mergeArrays(arr1, arr2);
        for(int i = 0; i < result.length; i++) {
            System.out.print(result[i] + " ");
        }
    }
}

*/


//Find Leaders in an Array
/*class Dday2{
	public static void findLeaders(int arr[]){
		int leader = arr[arr.length-1];
		System.out.println(leader+" ");
		for(int i=arr.length-2;i>=0;i--){
			if(arr[i] >=leader){
				leader = arr[i];
				System.out.println(leader+" ");
			}
		}
	}
	public static void main(String[] args){
		int[] arr = {16, 17, 4, 3, 5, 2};
		findLeaders(arr);
	}
}
*/

//Day 2 – Q10: Trapping Rain Water
/*class Dday2{
	public static int trapWater(int height[]){
		int totalWater = 0;
		for(int i=0; i<height.length; i++){
			int maxLeft =0;
			int maxRight = 0;
			
			for(int j=0; j<=i; j++){
				maxLeft = Math.max(maxLeft,height[j]);
			}
			
			for(int j=i; j<height.length; j++){
				maxRight=Math.max(maxRight,height[j]);
			}
			int water = Math.min(maxLeft,maxRight) - height[i];
			totalWater += water;
		}
		return totalWater ; 
	}
	public static void main(String[] args){
		int[] height = {0,1,0,2,1,0,1,3,2,1,2,1};
		System.out.println(trapWater(height));
	}
}*/


class Dday2 {
    public static int trapWater(int height[]) {
        int left = 0;
        int right = height.length - 1;
        int leftMax = 0;
        int rightMax = 0;
        int totalWater = 0;
        while (left < right) {
            if (height[left] < height[right]) {
                if (height[left] >= leftMax) {
                    leftMax = height[left];
                } else {
                    totalWater += leftMax - height[left];
                }
                left++;
            } else {
                if (height[right] >= rightMax) {
                    rightMax = height[right];
                } else {
                    totalWater += rightMax - height[right];
                }
                right--;
            }
        }
        return totalWater;
    }
    public static void main(String[] args) {
        int[] height = {0,1,0,2,1,0,1,3,2,1,2,1};
        System.out.println(trapWater(height));
    }
}

