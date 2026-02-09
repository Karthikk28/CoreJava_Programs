package Matrix;

public class MaxSubarray {
	 public static int maxProduct(int[] nums) {
	        int maxP = nums[0];
	        int minP = nums[0];
	        int OP = nums[0];

	        for (int i = 1; i < nums.length; i++) {
	            int n = nums[i];

	            if (n < 0) {
	                int temp = maxP;
	                maxP = minP;
	                minP = temp;
	            }

	            maxP = Math.max(n, maxP * n);
	            minP = Math.min(n, minP * n);

	            OP = Math.max(OP, maxP);
	        }

	        return OP;
	    }

	    public static void main(String[] args) {
	        int[] array = {-2, 3, -4};
	        System.out.println(maxProduct(array));
	    }
	}
