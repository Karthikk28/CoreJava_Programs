package Matrix;
import java.util.*;
public class KthLarEle {


	    public static int kthlargest(int[] nums, int k) {

	        PriorityQueue<Integer> minHeap = new PriorityQueue<>();

	        for (int n : nums) {
	            minHeap.add(n);

	            if (minHeap.size() > k) {
	                minHeap.poll();
	            }
	        }

	        return minHeap.peek(); 
	    }

	    public static void main(String[] args) {
	        int[] array = {3, 2, 1, 5, 6, 4};
	        int k = 1;

	        System.out.println("Kth Largest = " + kthlargest(array, k));
	    }
	}

