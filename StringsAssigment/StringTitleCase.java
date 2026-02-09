package StringsAssigment;

public class StringTitleCase {
	    public static void main(String[] args) {
	        char[] s = {'w','e','l','c','o','m','e',' ','t','o',' ','j','a','v','a',' ','p','r','o','g','r','a','m','m','i','n','g'};
	    
	        int n = 0;
	        while (true) {
	            try { 
	            	char temp = s[n]; n++; 
	            	} 
	            catch(Exception e){ 
	            	break;
	            	}
	        }

	        boolean newWord = true;

	        for (int i = 0; i < n; i++) {
	            if (s[i] == ' ') {
	                System.out.print(' ');
	                newWord = true;
	            } else {
	                char c = s[i];
	                if (newWord && c >= 'a' && c <= 'z') {
	                    c = (char)(c - 32); 
	                }
	                System.out.print(c);
	                newWord = false;
	            }
	        }
	    }
}
