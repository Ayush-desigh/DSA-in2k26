package String;

public class FrequencyOfEachCharacter {

    public static void main(String[] args) {
        

        getFrequentCharacter("bhddhbasaaa");
    }

     public static char getFrequentCharacter(String s)
    {
        int arr[]=new int[128];
        for(int i=0;i<s.length();i++)
        {
            arr[s.charAt(i)]++;
        }

        int max=Integer.MIN_VALUE;
        char c=' ';
        for(int i=0;i<arr.length;i++)
        {
               if(arr[i]>0)
               {
                System.out.println("Frequency of Character "+(char)i+" is "+arr[i]);
               }
        }

        return c;

    }
    
}
