//Q36. Roman to Integer
/*class Dday9{
	public static int getValue(char ch){
		switch(ch){
			case 'I':return 1;
			case 'V': return 5;
            case 'X': return 10;
            case 'L': return 50;
            case 'C': return 100;
            case 'D': return 500;
            case 'M': return 1000;
			default: return 0;
		}
	}
	public static int romanToInt(String str){
		int total = 0;
		int previous =0;
		for(int i=str.length()-1;i>=0;i--){
			
			int current = getValue(str.charAt(i));
			
			if(current < previous){
				total = total-current ;
			}else{
				total = total+current;
			}
			previous = current ;
		}
		return total;
	}
	public static void main (String[] args){
		String str = "MCMXCIV";
		System.out.println(romanToInt(str));
	}
}*/


/*class Dday9 {
    public static void main(String[] args) {
        String str = "MCMXCIV";
        int total = 0;
        int previous = 0;
        for (int i = str.length() - 1; i >= 0; i--) {
            int current = 0;
            char ch = str.charAt(i);
            if (ch == 'I') current = 1;
            else if (ch == 'V') current = 5;
            else if (ch == 'X') current = 10;
            else if (ch == 'L') current = 50;
            else if (ch == 'C') current = 100;
            else if (ch == 'D') current = 500;
            else if (ch == 'M') current = 1000;

            if (current < previous) {
                total = total - current;
            } else {
                total = total + current;
            }

            previous = current;
        }

        System.out.println(total);
    }
}
*/

//Q37.Valid Parentheses.  Question: Given a string containing brackets (), {}, [], check whether the brackets are balanced or not.
/*import java.util.Stack;
class Dday9{
	public static void main (String[] args){
		String str = "()[]{}";
		
		Stack<Character> st = new Stack<>();
		
		boolean valid = true ;
		for(int i=0;i<str.length();i++){
			char ch = str.charAt(i);
			
			if(ch == '(' || ch == '{' || ch == '['){
				st.push(ch);
			}else{
				if(st.isEmpty()){
					valid = false;
					break;
				}
				char top = st.pop();
				
				if ((ch == ')' && top != '(') ||
                    (ch == '}' && top != '{') ||
                    (ch == ']' && top != '[')) {
						valid = false;
						break;
					}
			}
		}
		if(!st.isEmpty()){
			valid = false;
		}
		System.out.println(valid);
	}
}
*/

//Q38. Longest Common Prefix
//Question: Given an array of strings, find the longest common prefix shared by all strings.
/*class Dday9 {
    public static void main(String[] args) {
        String arr[] = {"flower", "flow", "flight"};
        String prefix = arr[0];
        for (int i = 1; i < arr.length; i++) {
            while (!arr[i].startsWith(prefix)) {
                prefix = prefix.substring(0, prefix.length() - 1);
            }
        }
        System.out.println(prefix);
    }
}
*/

//Q39. String Compression (Run-Length Encoding)
/*class Dday9 {
    public static void main(String[] args) {
        String str = "aaabbbcc";
        String result = "";
        int count = 1;
        for (int i = 0; i < str.length() - 1; i++) {
            if (str.charAt(i) == str.charAt(i + 1)) {
                count++;
            } else {
                result = result + str.charAt(i) + count;
                count = 1;
            }
        }
        result = result + str.charAt(str.length() - 1) + count;
        System.out.println(result);
    }
}
*/

//Q40. Find All Permutations of a String
//Question: Given a string, print all possible arrangements (permutations) of its characters.

class Dday9 {

    public static void permutation(char arr[], int index) {

        if (index == arr.length) {
            System.out.println(arr);
            return;
        }

        for (int i = index; i < arr.length; i++) {

            char temp = arr[index];
            arr[index] = arr[i];
            arr[i] = temp;

            permutation(arr, index + 1);

            temp = arr[index];
            arr[index] = arr[i];
            arr[i] = temp;
        }
    }

    public static void main(String[] args) {

        String str = "ABC";

        char arr[] = str.toCharArray();

        permutation(arr, 0);
    }
}

