//Q1 – Second Largest Element
/*
class NDay4{
	public static void main(String [] args){
		
		int arr[] = {12, 35, 1, 10, 34, 1};
		int max =arr[0];
		int sec_max =0; 
		
		for(int i=0;i<arr.length;i++){
			if(arr[i] > max){
				sec_max = max;
				max = arr[i];
			}else if(arr[i] > sec_max  && arr[i] != max){
				sec_max = arr[i];
			}
		}
		System.out.println("Second maximum is    "+ sec_max);
	}
}
*/


/*
class NDay4{

    static Integer secondLargest(int[] arr) {

        if (arr.length < 2) {
            return null;
        }
        int max = arr[0];
        int sec_max = Integer.MIN_VALUE;

        for (int i = 1; i < arr.length; i++) {
            if (arr[i] > max) {
                sec_max = max;
                max = arr[i];
            } else if (arr[i] > sec_max && arr[i] != max) {
                sec_max = arr[i];
            }
        }
        if (sec_max == Integer.MIN_VALUE) {
            return null;
        }
        return sec_max;
    }
    public static void main(String[] args) {

        int arr[] = {12, 35, 1, 10, 34, 1};

        Integer result = secondLargest(arr);

        if (result != null) {
            System.out.println("Second largest: " + result);
        } else {
            System.out.println("Second largest does not exist");
        }
    }
}
*/

/*Q2. Rotate an Array by K Positions

class NDay4{
	 static void rotateArray(int arr[], int k){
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
		int arr[] = {1, 2, 3, 4, 5, 6, 7};
		int k = 3;
		rotateArray(arr,k);
	}
}

*/
//. Print numbers from 1 to 100 that are divisible by both 3 and 5.
/*class NDay4{
	public static void main(String[]  args){
		for(int i=1;i<=100;i++){
			if(i % 3 == 0 &&  i % 5 == 0){
				System.out.println(i);
			}
		}
	}
}*/

/*Q4. Reverse the words in a string.

class NDay4{
	public static void main(String[] args){
		 String str = "Java in Programming";
		 
		 String arr[] = str.split(" ");
		 
		 for(int i=arr.length-1;i>=0;i--){
			 System.out.print(arr[i]+" ");
		 }
	}
}*/

/* Find the largest and second-largest element in an array.
Input: {10, 25, 5, 40, 30}

class NDay4{
	public static void main(String[] args){
		int arr[] =  {10, 25, 5, 40, 30};
		int largest = Integer.MIN_VALUE;
		int second = Integer.MIN_VALUE;
		
		
		for(int i =0;i<arr.length;i++){
			if(arr[i]> largest){
				second  = largest;
				largest = arr[i];
			}else if(arr[i] > second  && arr[i] !=largest){
				second = arr[i];
			}
		}
		System.out.println("Largest: " + largest);
        System.out.println("Second Largest: " + second);
	}
}
*/

//Q2. Count the number of vowels in a string.
/*class NDay4{
	public static void main(String[] args){
		 String str = "Bhushan";
        int count = 0;
		
		str = str.toLowerCase();
		
		for(int i=0;i<str.length()-1;i++){
			char ch =  str.charAt(i);
			
			if(ch == 'a' || ch=='e' || ch=='i' || ch == 'o' ||ch =='u'){
				count++;
			}
		}
		System.out.println(count);
	}
}
*/

/*Q1. Check whether a given string is a palindrome or not.
*/
class NDay4{
	public static  void main(String[] args){
		String str = "madam";
		
		String rev = "";

		for(int i=str.length()-1;i>=0;i--){
			rev = rev + str.charAt(i);
		}
		if(str.equals(rev)){
			System.out.println("String is palindrome");
		}else{
			System.out.println("String is not Palindrome");
		}
	}
}