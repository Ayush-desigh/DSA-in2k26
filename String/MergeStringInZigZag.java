package String;

public class MergeStringInZigZag {
    

    public static void main(String[] args) {
        String s1="abcde";
        String s2="000000000";
        System.out.println("Zig-Zag String is "+(zigZag(s1, s2)));

    }

    public  static String zigZag(String s1,String s2)
    {
        StringBuilder sb=new StringBuilder();
        int i=0;
        while(i<s1.length() && i<s2.length())
        {
            sb.append(s1.charAt(i)).append(s2.charAt(i));
            i++;
        }
        if(i<s1.length())
        {
            sb.append(s1.substring(i));
        }
        if(i<s2.length())
        {
            sb.append(s2.substring(i));
        }
        return sb.toString();
    } 
}
