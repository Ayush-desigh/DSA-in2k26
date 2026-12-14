package Array.Matrix;

public class Check2DArray {
    

    
   

 public static boolean check(int arr[][],int arr1[][])
 {

    if(arr.length != arr1.length || arr[0].length!=arr1[0].length)
    {
        return false;
    }
     for(int i=0;i<arr.length;i++)
    {
        for(int j=0;j<arr1[i].length;j++)
        {
            if(arr[i][j]!=arr1[i][j])
            {
                return false;
               
            }
        }
    }
    return true;
 } 
    public static void main(String[] args) {
     
        int arr1[][]={
        { 10,20,33},
        { 40,50,60},
        { 70,80,90}
    };

    int arr2[][]={
        { 10,20,30},
        { 40,50,60},
        { 70,80,90}
    };

    if(check(arr2, arr1))
    {
        System.out.println("Given arrays are same");
    }
    else
    {
         System.out.println("Givwen arrays are not same");
    }
    }
}
