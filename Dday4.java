//Q16. Find the Element that Appears Once
/*
class Dday4{
	public static void findSingleElement(int arr[]){
		for(int i=0;i<arr.length;i++){
			boolean isDuplicate = false;
			for(int j=0;j<arr.length;j++){
				if(i != j && arr[i] == arr[j]){
					isDuplicate = true;
					break;
				}
			}
			if(!isDuplicate){
				System.out.println(arr[i]);
				return;
			}
		}
	}
	public static void main(String[] args){
		int arr[] = {4, 1, 2, 1, 2};
		findSingleElement(arr);
	}
}
*/

/*Day 4 – Q17: Chocolate Distribution Problem
Problem: Given an array where each element represents the number of chocolates in a packet,
distribute packets to m students such that the difference between the maximum and minimum chocolates is minimum.
*/
/*import java.util.*;
class Dday4{
	public static int chocolateDistribution(int arr[], int m){
		if (m <= 0 || m > arr.length) {
            return -1;
        }
		Arrays.sort(arr);
		int minDiff = Integer.MAX_VALUE;
		for(int i=0;i<=arr.length-m;i++){
			int min = arr[i];
			int max = arr[i+m-1];
			
			int diff  = max -min;
			if (diff < minDiff) {
                minDiff = diff;
            }
			System.out.print("Group: ");
			for (int j = i; j < i + m; j++) {
                System.out.print(arr[j] + " ");
            }
			System.out.println("difference "+diff);
		}
		  return minDiff;
	}
	public static void main(String[] args){
		int arr[] = {7, 3, 2, 4, 9, 12, 56};
		int m = 3;
		System.out.println("Minimum Difference: "
                + chocolateDistribution(arr, m));
	}
}
*/

//Day 4 – Q18: Dutch National Flag
/*class Dday4{
	public static void  sortArray(int arr[]) {
		int count0 = 0;
		int count1 = 0;
		int count2 = 0;
		
		for(int i=0;i<arr.length;i++){
			if(arr[i] == 0){
				count0++;
			}else if(arr[i] == 1){
				count1++;
			}else{
				count2++;
			}
		}
		int index = 0;
		while (count0-- > 0) {
            arr[index++] = 0;
        }

        while (count1-- > 0) {
            arr[index++] = 1;
        }

        while (count2-- > 0) {
            arr[index++] = 2;
        }
	}
	public static void main(String[] args) {

        int arr[] = {0, 1, 2, 0, 1, 2};

        sortArray(arr);

        for (int x : arr) {
            System.out.print(x + " ");
        }
    }
}
*/
class Dday4{
	public static int maxProfit(int prices[]){
		int minPrice = prices[0];
        int maxProfit = 0;
		
		for (int i = 1; i < prices.length; i++) {

            // Update minimum buying price
            if (prices[i] < minPrice) {
                minPrice = prices[i];
            }

            // Calculate profit
            int profit = prices[i] - minPrice;

            // Update maximum profit
            if (profit > maxProfit) {
                maxProfit = profit;
            }
        }
		return maxProfit;
	}
	public static void main(String[] args){
		int arr[]={7, 1, 5, 3, 6, 4};
		maxProfit(arr);
		 System.out.println("Maximum Profit: " + maxProfit(arr));
	}
}
/*class Dday4{
	public static void main(String[] args){
		
	}
}*/