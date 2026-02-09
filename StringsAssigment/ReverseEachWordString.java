package StringsAssigment;
 
public class ReverseEachWordString {
	    public static void main(String[] args) {
	        char[] s = {'J','a','v','a',' ','i','s',' ','a','w','e','s','o','m','e'};
	        
	        int n = 0;
	        while (true) {
	        	try {
	        		char temp = s[n]; n++;
	        		}
	        	catch(Exception e){
	        		break;
	        		}
	        	}
	        
	        char[] result = new char[n];
	        int resIndex = 0;
	        int start = 0;
 
	        for (int i = 0; i <= n; i++) {
	            if (i == n || s[i] == ' ') {
	            
	                for (int j = i - 1; j >= start; j--) {
	                    result[resIndex++] = s[j];
	                }
	                if (i != n) result[resIndex++] = ' ';
	                start = i + 1;
	            }
	        }
 
	
	        for (int i = 0; i < resIndex; i++) System.out.print(result[i]);
	    }
	}
 
 