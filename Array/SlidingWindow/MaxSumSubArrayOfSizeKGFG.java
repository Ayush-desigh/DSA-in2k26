package Array.SlidingWindow;

public class MaxSumSubArrayOfSizeKGFG {
    

     public  static int maxSubarraySum(int[] arr, int k) {
        // Code here
        
        int n=arr.length;
        int index=0;
        int maxSum=0;
         int sum=0;
        while(index<n && index<k)
        {
            sum+=arr[index++];
        }
        maxSum=sum;
        for(int i=1;i<n-k+1;i++)
        {
            int prev=arr[i-1];
            int next=arr[i+k-1];
           
         sum=sum+next-prev;
         maxSum=Math.max(maxSum,sum);
            
           
           
            
           
        }
        return maxSum;
    }

    public static void main(String[] args) {
        
      int  arr[] = {100, 40, 2, 10, 23, 3, 1, 0, 20}, k = 4;

      System.out.println(maxSubarraySum(arr, k));
    }
}
