package StringBufferMethods;

public class SetCharMethod {
public static void main(String []args) {
	StringBuffer sb = new StringBuffer("karthik");
	sb.setCharAt(6, 'i');
	System.out.println(sb);
}
}