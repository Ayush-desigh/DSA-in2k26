package String;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;

public class GroupAnagram1 {
    

     public static List<List<String>> groupAnagrams(String[] strs) {
        
        HashMap<String,List<String>> map=new HashMap<>();
        for(String s:strs)
        {
            char[] arr=s.toCharArray();
            Arrays.sort(arr);
            String key=new String(arr);
            List<String>  l=map.getOrDefault(key,new ArrayList<>());
            l.add(s);
            map.put(key,l);
        }
        return  new ArrayList<>(map.values());
    }

    public static void main(String[] args) {
        String[] strs = new String[]{"eat", "tea", "tan", "ate", "nat", "bat"};
        List<List<String>> ans=groupAnagrams(strs);
        System.out.println(ans);
    }
}
