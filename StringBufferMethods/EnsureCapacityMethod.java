package StringBufferMethods;

public class EnsureCapacityMethod {

	public static void main(String[] args) {
		StringBuffer sb = new StringBuffer("karthik");
		sb.ensureCapacity(50);
		System.out.println(sb.capacity()); 

	}

}
