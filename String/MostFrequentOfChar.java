package String;

public class MostFrequentOfChar {

    public static void main(String[] args) {
        
        String s="degababcddcd";
        System.out.println(getFrequentCharacter(s));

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
                if(max<arr[i])
                {
                    max=arr[i];
                    c=(char)i;
                }
        }

        return c;

    }
    
}
