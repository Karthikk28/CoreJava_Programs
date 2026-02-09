package StringsAssigment;

public class OccurrencesEachCharacter {
	    public static void main(String[] args){
	        char[] s = {'b','a','n','a','n','a'};
	        int n=0; 
	        while(true){
	        	try{ 
	        		char temp=s[n]; n++; 
	        		}
	        	catch(Exception e){
	        		break;
	        		} 
	        	}

	        char[] printed = new char[n];
	        int p=0;

	        for(int i=0;i<n;i++){
	            int count=0;
	            boolean alreadyPrinted=false;
	            for(int j=0;j<p;j++) if(printed[j]==s[i]) alreadyPrinted=true;
	            if(alreadyPrinted) continue;

	            for(int j=0;j<n;j++) if(s[j]==s[i]) count++;
	            printed[p++] = s[i];
	            System.out.println(s[i]+" = "+count);
	        }
	    }
	}

