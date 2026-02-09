package StringsAssigment;

public class DuplicateCharacters {
	    public static void main(String[] args){
	        char[] s = {'p','r','o','g','r','a','m','m','i','n','g'};
	        int n=0; 
	        while(true){ 
	        	try{ 
	        		char temp=s[n]; n++; 
	        		} 
	        	catch(Exception e){
	        		break; 
	        		} 
	        	}

	        char[] res = new char[n];
	        int k=0;

	        for(int i=0;i<n;i++){
	            boolean dup=false;
	            for(int j=0;j<k;j++){
	                if(res[j]==s[i]){ dup=true; break; }
	            }
	            if(!dup) res[k++] = s[i];
	        }

	        for(int i=0;i<k;i++) System.out.print(res[i]);
	    }
	}
