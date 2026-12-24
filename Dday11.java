/*
Q46. Rabin-Karp String Matching
Problem: Find all occurrences of a pattern in a given text using the Rabin-Karp algorithm.
*/
/*class Dday11{
	public static void main(String[] args){
		String text = "GEEKS FOR GEEKS";
		String pat = "GEEK";
		
		int d = 256;
		int q = 101;
		
		int n= text.length();
		int m= pat.length();
		
		int p=0, t=0,h=1;
		//cal high power of d
		for(int i=0;i<m-1;i++){
			h =(h*d)%q;
		}
		//cal initial pattern and window hash
		for(int i=0;i<m;i++){
			p=(d*p+pat.charAt(i))%q;
			t=(d*t+text.charAt(i))%q;
		}
		//slide the window over the text 
		for(int i=0;i<=n-m;i++){
			//If hashes mathc . compare actual charactr
			if(p==t){
				int j;
				
				for(j=0;j<m;j++){
					if(text.charAt(i+j) !=pat.charAt(j)){
						break;
					}
				}
				if(j==m){
					System.out.println("Found at "+i);
				}
			}
			//Calc hash for the next window
			if(i < n-m){
				t=(d*(t-text.charAt(i)*h)+text.charAt(i+m))%q;
				
				if(t<0){
					t= t+q;
				}
			}
		}
	}
}
*/

/*
Q47. String to Integer (atoi)
Question: Implement atoi to convert a string into an integer.
*/
/*
class Dday11{
    public static int myAtoi(String str) {

        int i = 0;
        int sign = 1;
        long num = 0;

        // Step 1: Ignore leading spaces
        while (i < str.length() && str.charAt(i) == ' ') {
            i++;
        }

        // Step 2: Check sign
        if (i < str.length() && str.charAt(i) == '-') {
            sign = -1;
            i++;
        } else if (i < str.length() && str.charAt(i) == '+') {
            i++;
        }

        // Step 3: Convert digits into number
        while (i < str.length() &&
               str.charAt(i) >= '0' &&
               str.charAt(i) <= '9') {

            int digit = str.charAt(i) - '0';

            num = num * 10 + digit;

            // Step 4: Handle overflow
            if (sign * num > Integer.MAX_VALUE) {
                return Integer.MAX_VALUE;
            }

            if (sign * num < Integer.MIN_VALUE) {
                return Integer.MIN_VALUE;
            }

            i++;
        }

        return (int) (sign * num);
    }

    public static void main(String[] args) {

        String str = " -42";

        int result = myAtoi(str);

        System.out.println(result);
    }
}
*/


/*
Q48. Group Anagrams Together
Problem: Given an array of strings, group all anagrams together.
*/
/*
import java.util.*;

class Dday11 {
    public static void main(String[] args) {

        String arr[] = {"eat", "tea", "tan", "ate", "nat", "bat"};

        HashMap<String, ArrayList<String>> map = new HashMap<>();

        for (int i = 0; i < arr.length; i++) {

            char ch[] = arr[i].toCharArray();

            Arrays.sort(ch);

            String key = new String(ch);

            if (!map.containsKey(key)) {
                map.put(key, new ArrayList<>());
            }

            map.get(key).add(arr[i]);
        }

        System.out.println(map.values());
    }
}
*/

/*
Q49. Smallest Window Containing All Distinct Characters
Question: Find the smallest substring that contains all distinct characters of the given string.
*/

/*import java.util.*;
class Dday11 {
    public static void main(String[] args) {
        String s = "aabcbcdbca";
        HashSet<Character> set = new HashSet<>();
        for (int i = 0; i < s.length(); i++) {
            set.add(s.charAt(i));
        }
        int distinct = set.size();
        HashMap<Character, Integer> map = new HashMap<>();
        int left = 0;
        int minLength = s.length();
        int start = 0;
        for (int right = 0; right < s.length(); right++) {
            char ch = s.charAt(right);
            map.put(ch, map.getOrDefault(ch, 0) + 1);
            while (map.size() == distinct) {
                int windowLength = right - left + 1;
                if (windowLength < minLength) {
                    minLength = windowLength;
                    start = left;
                }
                char leftChar = s.charAt(left);
                map.put(leftChar, map.get(leftChar) - 1);
                if (map.get(leftChar) == 0) {
                    map.remove(leftChar);
                }
                left++;
            }
        }
        System.out.println(s.substring(start, start + minLength));
    }
}*/

/*
Q50. Generate All Binary Strings of Length N
Question: Print all possible binary strings of length N.
*/
class Dday11{

    public static void generate(String str, int n) {

        if (str.length() == n) {
            System.out.println(str);
            return;
        }

        generate(str + "0", n);
        generate(str + "1", n);
    }

    public static void main(String[] args) {

        int n = 2;

        generate("", n);
    }
}
