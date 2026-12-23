//Q41. Minimum Window Substring
//Question: Given two strings s and t, find the smallest substring of s that contains all characters of t.
/*import java.util.*;
class Dday10{
	public static void  main(String[] args){
		String s="ADOBECODEBANC";
		String t="ABC";
		
		HashMap<Character, Integer> map = new HashMap<>();
		
		for(int i=0;i<t.length();i++){
			char ch = t.charAt(i);
			map.put(ch,map.getOrDefault(ch, 0)+1);
		}
		
		int left =0;
		int minLength = Integer.MAX_VALUE;
		int start = 0;
		
		HashMap<Character,Integer>window=new HashMap<>();
		
		for(int right =0;right<s.length();right++){
			char ch = s.charAt(right);
			
			window.put(ch, window.getOrDefault(ch,0)+1);
			
			while(window.containsKey('A')&&
						window.containsKey('B')&&
						window.containsKey('C')){
							if(right - left+1<minLength){
								minLength= right-left+1;
								start = left ;
							}
							
							char leftChar = s.charAt(left);
							window.put(leftChar,window.get(leftChar)-1);
							
							if(window.get(leftChar)==0){
								window.remove(leftChar);
							}
							left++;
						}
		}
		if(minLength==Integer.MAX_VALUE){
			System.out.println("");
		}else{
			System.out.println(s.substring(start,start+minLength));
		}
	}
}
*/


/*Q42. Count Occurrences of Pattern in Text (KMP Algorithm)
Problem: Given a text and a pattern, count how many times the pattern occurs in the text.
*/
/*class Dday10{
	public static int[] createLPS(String pat) {
    int lps[] = new int[pat.length()];

    int len = 0;
    int i = 1;
	
	while(i<pat.length()){
		if(pat.charAt(i)==pat.charAt(len)){
			len++;
			lps[i]=len;
			i++;
		}else{
			if(len !=0){
				len = lps[len -1];
			}else{
				lps[i] = 0;
				i++;
			}
		} 
	}
	return lps;
}
	public static void main (String[] args){
		String text = "AABAABAAB";
		String pat = "AAB";
		int lps[] = createLPS(pat);
		int i=0;
		int j=0;
		int count = 0;
		 while (i < text.length()) {
            if (text.charAt(i) == pat.charAt(j)) {
                i++;
                j++;
            }
            if (j == pat.length()) {
                count++;
                j = lps[j - 1];
            } else if (i < text.length() &&
                       text.charAt(i) != pat.charAt(j)) {
                if (j != 0) {
                    j = lps[j - 1];
                } else {
                    i++;
                }
            }
        }
        System.out.println(count);
	}
}*/


//Q43. Reverse Words in a String
/*class Dday10{
	public static void main(String[] args){
		String str = " the sky is blue ";
		
		String word[] = str.trim().split("//s+");
		for(int i=word.length-1;i>=0;i--){
			System.out.print(word[i]+" ");
		}
	}
}
*/


//Q44. Check if Two Strings are Rotations of Each Other
//Problem: Check whether one string is a rotation of another string.
/*class Dday10 {
    public static void main(String[] args) {
        String s1 = "abcde";
        String s2 = "cdeab";

        if (s1.length() == s2.length()) {
            String temp = s1 + s1;

            if (temp.contains(s2)) {
                System.out.println(true);
            } else {
                System.out.println(false);
            }
        } else {
            System.out.println(false);
        }
    }
}
*/


//Q45. Longest Substring Without Repeating Characters
//Problem: Find the length of the longest substring that contains no repeated characters.
import java.util.*;
class Dday10{
	public static void main(String[] args){
		String str = "abcabcbb";
		
		HashSet <Character> set= new HashSet<>();
		int left =0;
		int maxLength = 0;
		
		for(int right =0;right <str.length();right++){
			
			while(set.contains(str.charAt(right))){
				set.remove(str.charAt(left));
				left++;
			}
			set.add(str.charAt(right));
			
			maxLength = Math.max(maxLength,right-left+1);
		}
		
		System.out.print(maxLength);
	}
}
