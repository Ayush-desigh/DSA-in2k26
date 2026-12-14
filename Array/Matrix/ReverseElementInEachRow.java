package Array.Matrix;

public class ReverseElementInEachRow {

    public static void main(String[] args) {
        
         int arr1[][]={
        { 10,20,33},
        { 40,50,60},
        { 70,80,90}
    };
    print(arr1);
    int ans[][]=reverseRow(arr1);
    System.out.println("After reverse  Each row");
    print(ans);
    }


    public static int[][] reverseRow(int[][] a)
    {
        for(int i=0;i<a.length;i++)
        {
            reverse(a[i]);
        }
        return a;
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
    
}
