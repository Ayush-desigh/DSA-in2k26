package Array.Matrix;

public class TransposeMatrix {
    
    public static void main(String[] args) {
        int[][] matrix = new int[][]{{1, 2, 3,4}, { 5, 6,8,9}, {10, 11, 12,13}};
        print(matrix);
        int ans[][]=transpose(matrix);
        System.out.println("After Transpose");
        print(ans);

    }

     public  static int[][] transpose(int[][] matrix) {
        
         int row = matrix.length;
        int col = matrix[0].length;

        int[][] ans = new int[col][row];

        for(int i=0;i<row;i++)
        {
            for(int j=0;j<col;j++)
            {
                ans[j][i]=matrix[i][j];
            }
        }
        return ans;
    }

    public static void print(int arr[][])
    {
        for(int i=0;i<arr.length;i++)
        {
            for(int j=0;j<arr[0].length;j++)
            {
                System.out.print(arr[i][j]+"\t");
            }
            System.out.println();
        }
    }
}
