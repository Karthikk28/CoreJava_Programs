package StringsAssigment;

public class RotationCheck {
	    public static void main(String[] args) {
	        char[] s1 = {'a','b','c','d','e'};
	        char[] s2 = {'c','d','e','a','b'};

	        int n1 = 0;
	        int n2 = 0;

	      
	        while (true) {
	            try { 
	            char temp = s1[n1]; n1++; 
	            } 
	            catch(Exception e){ 
	            	break; 
	            	}
	        }
	        while (true) {
	            try { 
	            	char temp = s2[n2]; n2++; 
	            } 
	            catch(Exception e){ 
	            	break; 
	            	}
	        }

	        if (n1 != n2) {
	            System.out.println(false);
	            return;
	        }

	       
	        char[] s1s1 = new char[2 * n1];
	        for (int i = 0; i < n1; i++) 
	        	s1s1[i] = s1[i];
	        for (int i = 0; i < n1; i++) 
	        	s1s1[n1 + i] = s1[i];

	      
	        boolean check = false;
	        for (int i = 0; i <= s1s1.length - n2; i++) {
	            int j;
	            for (j = 0; j < n2; j++) {
	                if (s1s1[i + j] != s2[j]) 
	                	break;
	            }
	            if (j == n2) {
	                check = true;
	                break;
	            }
	        }

	        System.out.println(check);
	    }
	}