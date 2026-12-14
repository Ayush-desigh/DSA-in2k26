package Array.Matrix;

public class ReverseElementInEachColoumn {
    

    public static void main(String[] args) {
          int[][] matrix = new int[][]{{1, 2, 3,4}, { 5, 6,8,9}, {10, 11, 12,13}};
          print(matrix);
         int ans[][]= reverseCol(matrix);
         System.out.println("After Revrs by Coloumn");
         print(ans);

    }
    public static int[][] reverseCol(int[][] a)
    {
         int dummy[][]=transpose(a);
         reverseRow(dummy);
         a=transpose(dummy);
         return a;

    }

     public static void reverseRow(int[][] a)
    {
        for(int i=0;i<a.length;i++)
        {
            reverse(a[i]);
        }
        
    }
     public static void reverse(int[] a)
    {
        int start=0;
        int end=a.length-1;
        while(start<end)
        {
            int temp=a[start];
            a[start]=a[end];
            a[end]=temp;
            start++;
            end--;
        }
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
}
