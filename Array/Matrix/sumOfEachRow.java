package Array.Matrix;

public class sumOfEachRow {

    public static void main(String[] args) {
        
          int[][] a={{10,20,30},{10,20,30},{0,10,0}};
          for(int i=0;i<a.length;i++)
          {
            System.out.println(" For row "+i+" sum is "+getSumOfRow(a[i]));
          }
    }

    public static int getSumOfRow(int[] a)
    {
        int sum=0;
        for(int i=0;i<a.length;i++)
        {
            sum+=a[i];

        }
        return sum;
    }
    
}
