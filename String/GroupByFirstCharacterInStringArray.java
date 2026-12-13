package String;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public class GroupByFirstCharacterInStringArray {
    

    public static void getGroupByFirstCharacter(String[] st)
    {
        HashMap<Character,List<String>> map=new HashMap<>();
        for( String s:st)
        {
            char key=s.charAt(0);
            List<String> l=map.getOrDefault(key, new ArrayList<>());
            l.add(s);
            map.put(key, l);
        }
        System.out.println(map.values());
    }
    public static void main(String[] args) {
        
        String[] strs={"apple","banana","apricot","papaya","graps","mango","brinjil","blueBerry"};
        getGroupByFirstCharacter(strs);
    }
}
