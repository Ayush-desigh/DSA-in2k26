package String;

import java.util.Arrays;

public class UniqueCharacterInString {
    

    public static void main(String[] args) {
        
      char[] ans=  getFrequentCharacter("bhddhbasaaa");

      for(char c:ans)
      {
        System.out.println(c);
      }
      
    }

     public static char[] getFrequentCharacter(String s)
    {
        int arr[]=new int[128];
        for(int i=0;i<s.length();i++)
        {
            arr[s.charAt(i)]++;
        }

        char[] ans=new char[26];
        int index=0;
        for(int i=0;i<arr.length;i++)
        {
                if(arr[i]==1)
                {
                    ans[index++]=(char)i;
                }

        }

        return  Arrays.copyOf(ans, index) ;

    }
}
