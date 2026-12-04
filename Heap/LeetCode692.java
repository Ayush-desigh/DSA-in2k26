import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.PriorityQueue;
import java.util.Queue;

public class LeetCode692 {
    

     public static List<String> topKFrequent(String[] words, int k) {

        HashMap<String ,Integer> map=new HashMap<>();
        for( String word:words)
        {
            map.put(word,map.getOrDefault(word,0)+1);
        }
      
      Queue<String> q=new PriorityQueue<>((a,b)->
      {
        if(map.get(b)==map.get(a))
        {
           return a.compareTo(b);
           
            
        }

        return map.get(b)-map.get(a);
      });

      for(String s:map.keySet())
      {
        q.offer(s);
      }

      List<String> list=new LinkedList<>();
      while(list.size()<k)
      {
       list.add(q.poll());
      }
      return list;
        
    }

    public static void main(String[] args) {
        String[] words = new String[]{"the", "day", "is", "sunny", "the", "the", "the", "sunny", "is", "is"};
int k = 4;

 List <String> list=topKFrequent(words, k);
 System.out.println(list);
    }
}
