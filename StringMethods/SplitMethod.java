package StringMethods;

public class SplitMethod {

	public static void main(String[] args) {
		String s = "karthik,lokesh,pavan";
		String[] arr = s.split(",");

		for(String x : arr)
		    System.out.println(x);


	}

}
