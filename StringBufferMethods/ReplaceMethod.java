package StringBufferMethods;

public class ReplaceMethod {
	public static void main(String[]args) {
		StringBuffer sb = new StringBuffer("karthik");
		sb.replace(1, 4, "i");
		System.out.println(sb);

	}
}
