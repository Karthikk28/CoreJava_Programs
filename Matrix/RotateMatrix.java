package Matrix;

public class RotateMatrix {
	public static void rotate90(int[][] m) {
        int n = m.length;

        for (int i = 0; i < n; i++) {
            for (int j = i; j < n; j++) {
                int temp = m[i][j];
                m[i][j] = m[j][i];
                m[j][i] = temp;
            }
        }

        for (int i = 0; i < n; i++) {
            int left = 0;
            int right = n - 1;

            while (left < right) {
                int temp = m[i][left];
                m[i][left] = m[i][right];
                m[i][right] = temp;
                left++;
                right--;
	            }
	        }
	    }

	    public static void rotate180(int[][] m) {
	        rotate90(m);
	        rotate90(m);
	    }
	    public static void rotate270(int[][] m) {
	        rotate90(m);
	        rotate90(m);
	        rotate90(m);
	    }

	    public static void print(int[][] m) {
	        for (int[] row : m) {
	            for (int v : row) {
	                System.out.printf("%3d ", v);
	            }
	            System.out.println();
	        }
	    }

	    public static void main(String[] args) {

	        int[][] m = {
	            { 1,  2,  3,  4 },
	            { 5,  6,  7,  8 },
	            { 9, 10, 11, 12 },
	            {13, 14, 15, 16 }
	        };

	        System.out.println("Original Matrix:");
	        print(m);

	        rotate90(m);
	        System.out.println("\nAfter 90 rotation:");
	        print(m);

	        rotate90(m);
	        System.out.println("\nAfter 180 rotation:");
	        print(m);

	        rotate90(m);
	        System.out.println("\nAfter 270 rotation:");
	        print(m);
	    }
	}