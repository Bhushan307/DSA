//1.Reverse a string
/*class NDay3{
	public static void main (String[] args){
		String  str = "Jyoti";
		String rev = "";
		
		for(int i=str.length()-1;i>=0;i--){
			rev = rev + str.charAt(i);
		}
		
		System.out.print(rev);
	}
}*/
//2.Find a second larget elements
/*class NDay3{
	public static void main(String[] args){
		int[] arr = {10, 25, 5, 40, 30};
		
		int Largest = Integer.MIN_VALUE;
		int Second = Integer.MIN_VALUE;
		
		for(int i=0;i<arr.length;i++){
			if(arr[i] > Largest){
				Largest = Second;
				Largest = arr[i];
			}else if(arr[i] > Second && arr[i] != Largest){
				Second = arr[i];
			}
		}
		System.out.println(Largest);
		System.out.println(Second);		
	}
}*/

//3.Palindrome number
/*class NDay3{
	public static void main (String[] args){
		String str = "madam";
		
		String rev = "";
		
		for(int i=str.length()-1;i>=0;i--){
			rev = rev+str.charAt(i);
		}
		
		if(str.equals(rev)){
			System.out.println("String is palindrome");
		}else{
			System.out.println("String is not palindrome");
		}
	}
}*/

//4.Prime number
/*class NDay3{
	public static void main(String[] args){
		
		boolean isPrime = true;
		
		int num = 17;
		
		if(num <= 1){
			isPrime = false;
		}else{
			for(int i=2;i<num/2;i++){
				
				if(num % i == 0){
					isPrime = false;
					break;
				}
			}
		}
		 if (isPrime) {
            System.out.println("Prime Number");
        } else {
            System.out.println("Not Prime Number");
        }
	}
}*/

//Fibonacci series
/*import java.util.*;
class NDay3{
	public static void main(String[] args){
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a Number:");
		int n = sc.nextInt();
		
		int a =0;
		int b=1;
		
		for(int i=0;i<=n;i++){
			System.out.print(a+" ");
			
			int c = a+b;
			a = b;
			b = c;
		}
	}
}*/


/*import java.util.*;

class NDay3{
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter a Number:");
        int n = sc.nextInt();

        int fact = 1;

        for (int i = 1; i <= n; i++) {
            fact = fact * i;
        }

        System.out.println("Factorial: " + fact);
    }
}
*/

/*
import java.util.*;
class NDay3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a String:");
        String str = sc.nextLine();
        int vowels = 0;
        int consonants = 0;
        str = str.toLowerCase();
        for (int i = 0; i < str.length(); i++) {
            char ch = str.charAt(i);
            if (ch >= 'a' && ch <= 'z') {

                if (ch == 'a' || ch == 'e' || ch == 'i' ||
                    ch == 'o' || ch == 'u') {

                    vowels++;
                } else {
                    consonants++;
                }
            }
        }

        System.out.println("Vowels: " + vowels);
        System.out.println("Consonants: " + consonants);
    }
}
*/

//	Find duplicate elements in array

/*class NDay3{
	public static void main(String[] args){
		int[] arr = {10, 20, 30, 20, 40, 10, 50};
		
		for(int i=0;i<arr.length;i++){
			for(int j=i+1;j<arr.length;j++){
				if(arr[i] == arr[j]){
					System.out.print(arr[i]+" " );
					break;
				}
			}
		}
	}
}*/
//Sort an array
/*
class SortArray {
    public static void main(String[] args) {
        int[] arr = {5, 2, 8, 1, 9, 3};
        for (int i = 0; i < arr.length; i++) {
            for (int j = 0; j < arr.length - 1 - i; j++) {
                if (arr[j] > arr[j + 1]) {

                    int temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                }
            }
        }
        System.out.println("Sorted Array:");
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + " ");
        }
    }
}
*/


/*class NDay3{

    public static void main(String[] args) {

        int[] arr = {1, 2, 3, 5, 6};

        int n = 6;

        int expectedSum = n * (n + 1) / 2;

        int actualSum = 0;

        for (int i = 0; i < arr.length; i++) {
            actualSum = actualSum + arr[i];
        }

        int missing = expectedSum - actualSum;

        System.out.println("Missing Number: " + missing);
    }
}*/



/*import java.util.*;
class NDay3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a String:");
        String str = sc.nextLine();
        String result = "";
        for (int i = 0; i < str.length(); i++) {
            char ch = str.charAt(i);
            boolean found = false;
            for (int j = 0; j < result.length(); j++) {
                if (ch == result.charAt(j)) {
                    found = true;
                    break;
                }
            }
            if (!found) {
                result = result + ch;
            }
        }
        System.out.println("String after removing duplicates: " + result);
    }
}

*/

//Right angle
/*class NDay3{
	public static void main(String[] args){
		for(int i=0;i<=5;i++){
			for(int j=0;j<i;j++){
				System.out.print("* ");
			}
			System.out.println();
		}
	}
}*/

//Inverted Right-Angled Triangle
/*class NDay3{
	public static void main(String[] args){
		for(int i=5;i>0;i--){
			for(int j=0;j<i;j++){
				System.out.print("* ");
			}
			System.out.println();
		}
	}
}*/

/*class NDay3{
	public static void main(String[] args){
		int n =10;
		for(int i=1;i<n;i++){
			for(int j=1;j<=n-i;j++){
				System.out.print(" ");
			}
			for(int j=1;j<=2*i-1;j++){
				System.out.print("*");
			}
			System.out.println();
		}
	}
}*/

/*
    *
   ***
  *****
 *******
*********
 *******
  *****
   ***
    *
*/

/*class NDay3{
	public static void main(String[] args){
		int n =10;
		for(int i=1;i<n;i++){
			for(int j=1;j<=n-i;j++){
				System.out.print(" ");
			}
			for(int j=1;j<=2*i-1;j++){
				System.out.print("*");
			}
			System.out.println();
		}
		for(int i=n;i>0;i--){
			for(int j=1;j<=n-i;j++){
				System.out.print(" ");
			}
			for(int j=1;j<=2*i-1;j++){
				System.out.print("*");
			}
			System.out.println();
		}
	}
}*/

public class NDay3 {
    public static void main(String[] args) {

        int n = 5;

        for(int i = 1; i <= n; i++) {

            for(int j = 1; j <= i; j++) {
                System.out.print(i);
            }

            System.out.println();
        }
    }
}