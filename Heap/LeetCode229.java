import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public class LeetCode229 {
    

     public List<Integer> majorityElement(int[] nums) {
        

          HashMap<Integer,Integer> map=new HashMap<>();

        for(int i:nums)
        {
            map.put(i,map.getOrDefault(i,0)+1);
        }


    List<Integer> list=new ArrayList<>();
        for(int k:map.keySet())
        {
            if(map.get(k)>nums.length/3)
            {
               list.add(k);
            }
        }
        return list;
    }
}
