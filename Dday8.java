/*Q31.Reverse a String Without Extra Space
*/
/*class Dday8{
	public static void reverseString(String str){
		for(int i=str.length()-1;i>=0;i--){
			System.out.print(str.charAt(i));
		}
	}
	public static void reveString(String str){
		char arr[] = str.toCharArray();
		
		int start =0;
		int end = str.length()-1;
		
		while(start < end){
			char temp = arr[start];
			arr[start] =arr[end];
			arr[end] = temp;
			start++;
			end--;
		}
		System.out.println(arr);
	}
	public static void main(String[] args){
		String str = "hello";
		//reverseString(str);
		reveString(str);
	}
}
*/

//Q32 — Check if String is Palindrome
/*class Dday8{
		public static void ispalindrome(String str){
		String reverse = "";
		for(int  i=str.length()-1;i>=0;i--){
			reverse = reverse+str.charAt(i);
		}
		
		if(str.equals(reverse)){
			System.out.println("String is palondrome ");
		}else{
			System.out.println("String is not palindrome");
		}
	}
	public static boolean ispalindrome(String str){
		boolean ispalindrome = false;
		int start =0;
		int end = str.length()-1;
		while(start < end){
			if(str.charAt(start) !=str.charAt( end)){
				return false ;
			}
			start++;
			end--;
		}
		return true;
	}
	public static void main(String[] args){
		String str = "racecar";
		System.out.println(ispalindrome(str));
	}
}
*/

//Q33 — Check Anagram
/*import java.util.*;
class Dday8{
	public static boolean isAnagram(String str1,String str2){
		if(str1.length() != str2.length()){
			return false;
		}
		char arr1[] = str1.toCharArray();
		char arr2[]= str2.toCharArray();
		
		Arrays.sort(arr1);
		Arrays.sort(arr2);
		
		Arrays.equals(arr1,arr2);
		
	}
	public  static void main(String [] args){
		String str1 = "listen";
		String str2 = "silent";
		System.out.println(isAnagram(str1, str2));
	}
}*/


//Q34.Count and Say Sequence
/*class Dday8{
	public static String countSaySeq(int n){
		String result ="1";
		
		for(int i=1;i<n;i++){
			String next = "";
			int j = 0;
			
			while(j< result.length()){
				int count =1;
				
				while(j+1<result.length() && result.charAt(j) == result.charAt(j + 1)){
					count++;
					j++;
				}
				// Add count and digit
                next = next + count + result.charAt(j);

                j++;
			}
			result = next;
		}
		return result;
	}
	public static void main(String[] args){
		int n = 4;
		System.out.println(countSaySeq(n));
	}
}*/

//Q35 — Longest Palindromic Substring
class Dday8{
	public static String longestPalindrome(String str){
		String longest = "";
		
		for(int i=0;i<str.length();i++){
			for(int j=i;j<str.length();j++){
				String sub = str.substring(i, j+1);
				
				String rev ="";
			
				for(int k=sub.length()-1;k>=0;k--){
				rev = rev + sub.charAt(k);
				}
				if(sub.equals(rev)){
					if(sub.length() > longest.length()){
						longest = sub;
					}
				}
			}
		}
		return longest;
	}
	public static void main(String[] args){
		String str = "babad";
		System.out.println(longestPalindrome(str));
	}
}