import java.util.HashMap;
import java.util.PriorityQueue;
import java.util.Queue;

public class LeetCode1636 {
    

     public  static int[] frequencySort(int[] nums) {

        HashMap<Integer,Integer> map=new HashMap<>();
        for(int i:nums)
        {
            map.put(i,map.getOrDefault(i,0)+1);
        }

        Queue<Integer> q=new PriorityQueue<>((a,b)->{

    if(map.get(a).equals(map.get(b)))
    {
        return b-a;
    }

    return map.get(a)-map.get(b);
}
        
        );

        for(int i:map.keySet())
        {
            q.offer(i);
        }

        int ans[]=new int[nums.length];
        int index=0;
        while(!q.isEmpty())
        {
            int n=q.poll();
            int freq=map.get(n);
            for(int i=0;i<freq;i++){
                ans[index++]=n;
            }
        }
        return ans;
        
    }

    public static void main(String[] args) {
        int nums[]=new int[]{-1,1,-6,4,5,-6,1,4,1};
            int ans[]=frequencySort(nums);
            for(int i:ans)
            {
                System.out.println(i);
            }
    }
}
