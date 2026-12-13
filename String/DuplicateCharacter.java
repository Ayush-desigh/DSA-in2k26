package String;

import java.util.Arrays;

public class DuplicateCharacter {
    

    public static void main(String[] args) {
        
        String s="degababcc";
        char[] ans=getFrequentCharacter(s);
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
                if(arr[i]>1)
                {
                    ans[index++]=(char)i;
                }

        }

        return  Arrays.copyOf(ans, index) ;

    }

    
}

