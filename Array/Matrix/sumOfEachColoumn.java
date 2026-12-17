package Array.Matrix;

public class sumOfEachColoumn {

    public static void main(String[] args) {
        int[][] a={{10,20,30},{10,20,30},{0,10,0}};
        a=getTranspose(a);
           for(int i=0;i<a.length;i++)
          {
            System.out.println(" For coloumn "+i+" sum is "+getColoumnSum(a[i]));
          }

    }

    public static int[][] getTranspose(int[][] a)
    {
        int row=a.length;
        int col=a[0].length;
        int [][] ans=new int[col][row];

        for(int i=0;i<row;i++)
        {
            for(int j=0;j<col;j++)
            {
                ans[j][i]=a[i][j];
            }
        }
        return ans;
    }
    public static int getColoumnSum(int[] a)
    {
        int sum=0;
        for(int i=0;i<a.length;i++)
        {
           sum+=a[i];
        }
        return sum;
    }
    
}
