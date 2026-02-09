package StringMethods;

public class StringAllMethods {
public static void main(String[]args) {
	String name1= "karthik";
	String name2= "chowdary";
	int n=10;
	
	System.out.println("\nString length it takes full length of string:"+name1.length());
	System.out.println("\nString char it takes single char:"+name1.charAt(0));
	System.out.println("\nString upper case:"+name1.toUpperCase()+" "+"and String lower case:"+name2.toLowerCase());
	System.out.println("\nString equas:"+name1.equals(name2));
	System.out.println("\nString length:"+name1.contains("ik"));
	System.out.println("\nString start and end :"+name1.startsWith("karthik"));
	System.out.println("\nString substring:"+name2.substring(2));
	System.out.println("\nString index:"+name2.indexOf('a'));
	System.out.println("\nString replace:"+name1.replace('a','r'));
	System.out.println("String replaceAll:"+name1.replaceAll("karthik","chowdary"));
	System.out.println("\nString trim:"+name1.trim());
	String s = String.valueOf(n);
	System.out.println("\nstring valuse is:"+s);
	String s1 = String.join("-","karthik","chowdary"); 
	System.out.println("\nstring joins method:"+s1); 
	String s2=" ";
	System.out.println("\nstring empty method:"+s2.isEmpty()); 
	String s3 = "whitewhale"; 
	char[] ch = s3.toCharArray(); 
	for(char c : ch) 
	System.out.println(c); 
	String s4 = "karthik,lokesh,pavan"; 
	String[] arr = s4.split(","); 
	for(String x : arr) 
	System.out.println("Splits string based on delimiter:"+x); 
 }
}
