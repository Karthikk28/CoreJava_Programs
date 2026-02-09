package StringsAssigment;

public class StringContainsOnlyDigits {
	    public static void main(String[] args) {
	        char[] s = {'1','2','3','4','5'}; 
	        boolean check = true;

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
	            if (!(s[i] >= '0' && s[i] <= '9')) {
	                check = false;
	                break;
	            }
	        }

	        System.out.println(check);
	    }
	}

