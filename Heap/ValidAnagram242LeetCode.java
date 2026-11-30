import java.util.HashMap;

public class ValidAnagram242LeetCode {
    


      public static boolean isAnagram(String s, String t) {
        

        HashMap<Character,Integer> map=new HashMap<>();
        for(int i=0;i<s.length();i++)
        {
            char c=s.charAt(i);
            map.put(c,map.getOrDefault(c,0)+1);
        }

        for(int i=0;i<t.length();i++)
        {
            if(map.get(t.charAt(i))!=null)
            {
                if(map.get(t.charAt(i))==1)
                {
                    map.remove(t.charAt(i));
                }
                else
                {
                    map.put(t.charAt(i),map.get(t.charAt(i))-1);
                }
            }
            else
            {
                return false;
            }
        }
        return map.isEmpty();
    }


    public static void main(String[] args) {
        
      String   s = "anagram", t = "nagaram";
      if(isAnagram(s, t))
      {
        System.out.println("It is Anagram");
      }
      else
      {
        System.out.println("It is  not Anagram");
      }

    }
}
