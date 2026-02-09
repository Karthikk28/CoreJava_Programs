package StringsAssigment;

public class AnagramsCheck {
	    public static void main(String[] args){
	        char[] a = {'l','i','s','t','e','n'};
	        char[] b = {'s','i','l','e','n','t'};

	        int n1=0,n2=0; 
	        while(true){
	        	try{ 
	        	char temp=a[n1]; n1++; 
	        	} 
	        	catch(Exception e){ 
	        		break; 
	        		} 
	        	}
	        while(true){ 
	        	try{ 
	        	char temp=b[n2]; n2++; 
	        	} 
	        	catch(Exception e){
                       break; 
                     } 
	        	}

	        if(n1!=n2){ 
	        	System.out.println(false); 
	        	return; 
	        	}

	        int[] count = new int[256];
	        for(int i=0;i<n1;i++) count[a[i]]++;
	        for(int i=0;i<n2;i++) count[b[i]]--;

	        boolean check=true;
	        for(int i=0;i<256;i++) if(count[i]!=0) check=false;
	        System.out.println(check);
	    }
	}
