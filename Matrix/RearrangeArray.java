package Matrix;

public class RearrangeArray {

	    public static void rearrange(int[] array) {
	        int n = array.length;
	        int i = 0, j = 0;

	      
	        while (i < n && j < n) {

	            if (i % 2 == 0) {
	                if (array[i] >= 0) {
	                    i++;
	                } else {
	                    j = Math.max(j, i + 1);
	                    while (j < n && array[j] < 0) j++;
	                    if (j < n) swap(array, i, j);
	                }
	            }

	            else {
	                if (array[i] < 0) {
	                    i++;
	                } else {
	                    j = Math.max(j, i + 1);
	                    while (j < n && array[j] >= 0) j++;
	                    if (j < n) swap(array, i, j);
	                }
	            }
	        }
	    }

	    private static void swap(int[] arr, int a, int b) {
	        int temp = arr[a];
	        arr[a] = arr[b];
	        arr[b] = temp;
	    }

	    public static void main(String[] args) {
	        int[] array = {1, -2, 3, -4, -5, 6};

	        rearrange(array);

	        for (int x : array)
	            System.out.print(x + " ");
	    }
	}

