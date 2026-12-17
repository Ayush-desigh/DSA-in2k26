
package Array.Matrix;

public class MultiplicationOf2DArray {

    public static void main(String[] args) {

        int[][] a = {
            {1, 2, 3},
            {4, 5, 6}
        };

        int[][] b = {
            {7, 8},
            {9, 10},
            {11, 12}
        };

        int[][] ans = getMultiplication(a, b);

        print(ans);
    }

    public static int[][] getMultiplication(int[][] a, int[][] b) {

        int row1 = a.length;
        int col1 = a[0].length;

        int row2 = b.length;
        int col2 = b[0].length;

        if (col1 != row2) {
            System.out.println("Matrix multiplication not possible");
            return new int[0][0];
        }

        int[][] ans = new int[row1][col2];

        for (int i = 0; i < row1; i++) {

            for (int j = 0; j < col2; j++) {

                for (int k = 0; k < col1; k++) {

                    ans[i][j] += a[i][k] * b[k][j];

                }
            }
        }

        return ans;
    }

    public static void print(int[][] arr) {

        for (int i = 0; i < arr.length; i++) {

            for (int j = 0; j < arr[0].length; j++) {

                System.out.print(arr[i][j] + "\t");
            }

            System.out.println();
        }
    }
}
