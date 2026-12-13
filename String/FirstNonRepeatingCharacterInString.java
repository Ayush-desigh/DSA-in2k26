package String;

import java.util.Arrays;

public class FirstNonRepeatingCharacterInString {
    

    public static void main(String[] args) {
        System.out.println(getFrequentCharacter("aabbccddgh"));
    }

         public static char getFrequentCharacter(String s)
    {
        int arr[]=new int[128];
        for(int i=0;i<s.length();i++)
        {
            arr[s.charAt(i)]++;
        }

       for(int i=0;i<arr.length;i++)
       {
        if(arr[i]==1)
        {
            return (char)i;
        }
       }
       return ' ';
       

    }
}
