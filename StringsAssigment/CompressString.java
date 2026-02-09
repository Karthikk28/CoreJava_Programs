package StringsAssigment;

public class CompressString {
	    public static void main(String[] args) {
	        char[] s = {'a','a','a','b','b','c','c'};
	        int n = 0;
	        while (true) {
	            try { 
	            	char temp = s[n]; n++; 
	            } 
	            catch(Exception e){ 
	            	break; 
	            	}
	        }

	        char[] result = new char[2 * n]; 
	        int k = 0;

	        int i = 0;
	        while (i < n) {
	            char c = s[i];
	            int count = 1;
	            while (i + count < n && s[i + count] == c) {
	                count++;
	            }
	        
	            result[k++] = c;

	         
	            if (count > 9) { 
	                String temp = "" + count; 
	                char[] tempArr = new char[temp.length()];
	                for (int t = 0; t < temp.length(); t++) 
	                	tempArr[t] = temp.charAt(t);
	                for (int t = 0; t < tempArr.length; t++) 
	                	result[k++] = tempArr[t];
	            } else {
	                result[k++] = (char) (count + '0');
	            }

	            i += count;
	        }

	       
	        for (int j = 0; j < k; j++) 
	        	System.out.print(result[j]);
	    }
	}
