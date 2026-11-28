import java.util.HashMap;
import java.util.PriorityQueue;
import java.util.Queue;

public class LeetCode2404 {
    

     public static int mostFrequentEven(int[] nums) {

        HashMap<Integer,Integer> map=new HashMap<>();
        for(int i:nums)
        {
            if(i%2==0)
            {
                map.put(i,map.getOrDefault(i,0)+1);
            }
        }
         if(map.isEmpty()) {
            return -1;
        }


        Queue<Integer> q=new PriorityQueue<>((a,b)->
        {
            
            if(map.get(a).equals(map.get(b)))
            {
                return a-b;
            }
          return   map.get(b)-map.get(a);

    });
          for(int i:map.keySet())
          {
            q.offer(i);
          }

        return q.peek();
        
    }


    public static void main(String[] args) {
        
        int nums[]= new int[]{0,1,2,2,4,4,1};
        int ans=mostFrequentEven(nums);
        System.out.println(ans);
    }
}
