package Array.Matrix;

public class Creation {
    

    public static void main(String[] args) {
        
        int arr[][]=new int[3][4];
            int n=1;
          for(int i=0;i<arr.length;i++)
        {
            for(int j=0;j<arr[0].length;j++)
            {
                arr[i][j]=n++;
            }
            
        }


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
