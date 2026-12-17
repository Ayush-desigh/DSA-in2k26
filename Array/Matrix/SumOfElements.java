package Array.Matrix;

public class SumOfElements {
    

    public static void main(String[] args) {
        

        int[][] a={{10,20,30},{10,20,30},{0,0,0}};
        System.out.println(getSum(a)); 
    }

    public static int getSum(int[][] a)
    {
        int sum=0;
        for(int i=0;i<a.length;i++)
        {
            for(int j=0;j<a[0].length;j++)
            {
                sum+=a[i][j];
            }
        }
        return sum;
    }
}
