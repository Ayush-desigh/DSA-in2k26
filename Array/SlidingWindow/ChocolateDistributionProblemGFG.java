package Array.SlidingWindow;

import java.util.Arrays;

public class ChocolateDistributionProblemGFG {
    

    public static  int findMinDiff(int arr[], int m) {
        // code here
        
        Arrays.sort(arr);
        int res=Integer.MAX_VALUE;
        for(int i=0;i<arr.length-m+1;i++)
        {
            int min=arr[i];
            int max=arr[i+m-1];
            res=Math.min(res,max-min);
        }
        return res;
        
    }

    public static void main(String[] args) {
       int[] arr = {3, 4, 1, 9, 56, 7, 9, 12};int m = 5;
     
       System.out.println(  findMinDiff(arr, m));
    }
}
