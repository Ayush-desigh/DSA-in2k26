package Array.SlidingWindow;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

public class FirstNegativeInWindowsOfSizeKGFG {
    
    static List<Integer> firstNegInt(int arr[], int k) {
        // code here
        
        int n=arr.length;
        Queue<Integer> q=new LinkedList<>();
        int index=0;
        while(index<k)
        {
            if(arr[index]<0)
            {
                q.offer(arr[index]);
            }
            index++;
        }
        List<Integer> res=new ArrayList<>();
      //  int res[]=new int[n-k+1];
        res.add((q.isEmpty())?0:q.peek());
        for(int i=1;i<n-k+1;i++)
        {
            if(arr[i-1]<0)
            {
                q.poll();
            }
             if(arr[i+k-1]<0)
            {
                q.offer(arr[i+k-1]);
            }
            res.add(q.isEmpty()?0:q.peek());
        }
        return res;
    }

    public static void main(String[] args) {
        
        int arr[] = {12, -1, -7, 8, -15, 30, 16, 28} , k = 2;
        List<Integer> list=firstNegInt(arr, k);
        for(int i:list)
        {
            System.out.print(i+" ");
        }
    }
}
