package StringsAssigment;

public class FirstNonRepeatedCheck {
	    public static void main(String[] args){
	        char[] s = {'s','w','i','s','s'};
	        int n=0;
	        while(true){
	        	try{ 
	        		char temp=s[n]; n++; 
	        		} 
	        	catch(Exception e){ 
	        			break; 
	        			} 
	        	}

	        for(int i=0;i<n;i++){
	            int count=0;
	            for(int j=0;j<n;j++) 
	            	if(s[i]==s[j]) count++;
	            if(count==1){ 
	            	System.out.println(s[i]);
	            break; 
	            }
	        }
	    }
	}
