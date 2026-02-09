package StringsAssigment;

public class PalindromeSubstring {
	    public static void main(String[] args) {
	        char[] s = {'b','a','b','a','d'};  
	        char[] longest = {};             

	        int n = 0;
	        while (true) { 
	            try {
	                char temp = s[n];
	                n++;
	            } catch(Exception e) {
	                break;
	            }
	        }

	        for (int i = 0; i < n; i++) {
	            char[] p1 = expand(s, i, i, n);     
	            char[] p2 = expand(s, i, i+1, n);  

	            if (p1.length > longest.length) longest = p1;
	            if (p2.length > longest.length) longest = p2;
	        }

	        for (int i = 0; i < longest.length; i++) System.out.print(longest[i]);
	    }

	    static char[] expand(char[] s, int left, int right, int n) {
	       
	        while (left >= 0 && right < n && s[left] == s[right]) {
	            left--;
	            right++;
	        }
	        int len = right - left - 1;
	        char[] res = new char[len];
	        for (int i = 0; i < len; i++) res[i] = s[left + 1 + i];
	        return res;
	    }
	}
