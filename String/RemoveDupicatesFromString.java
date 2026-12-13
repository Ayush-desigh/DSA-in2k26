package String;

public class RemoveDupicatesFromString {
    

    public static void main(String[] args) {
        

        System.out.println(getDuplicateFreeString("aabbccddeeffgghh"));
    }

    public static String getDuplicateFreeString(String s)
    {
        int arr[]=new int[128];
        for(int i=0;i<s.length();i++)
        {
            arr[s.charAt(i)]++;
        }

        StringBuilder sb=new StringBuilder();
        for(char c:s.toCharArray())
        {
            if(arr[c]>0)
            {
                sb.append(c);
                arr[c]=0;
            }
        }

        return sb.toString();
    }
}
