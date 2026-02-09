package Matrix;
import java.util.*;

public class LongestConsecutive {


	    public static int longestConsecutive(int[] nums) {
	        HashSet<Integer> set = new HashSet<>();

	        for (int n : nums) {
	            set.add(n);
	        }

	        int longest = 0;

	        for (int n : set) {

	            if (!set.contains(n - 1)) {  
	                int current = n;
	                int count = 1;

	                while (set.contains(current + 1)) {
	                    current++;
	                    count++;
	                }

	                longest = Math.max(longest, count);
	            }
	        }

	        return longest;
	    }

	    public static void main(String[] args) {
	        int[] array = {100, 4,200, 1, 3, 2,5,6,7,8};
	        System.out.println(longestConsecutive(array)); 
	    }
	}

