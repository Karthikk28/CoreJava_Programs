package StringMethods;

public class ReplaceMethod {
	public static void main(String[]args) {
	String name = "karthik";

	System.out.println(name.replace('k', 'c'));
	System.out.println(name.replaceAll("arth", "howd"));
	System.out.println(name.replaceAll("ik", "ary"));
	System.out.println(name.replaceAll("karthik", "chowdary"));

}
}