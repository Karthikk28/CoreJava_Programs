package StringBufferMethods;

public class DeleteMethod {
	public static void main(String[]args) {
		StringBuffer sb = new StringBuffer("Programming");
		sb.delete(3, 7);
		System.out.println(sb);

	}
}
