public class reverseString {

    public static StringBuilder reverse(String s)
    {
        StringBuilder sb=new StringBuilder();
        for(int i=0;i<s.length();i++)
        {

            sb.insert(0, s.charAt(i));
        }
        return sb;
    }

     public static StringBuilder reverse2(String s)
    {
        StringBuilder sb=new StringBuilder();
        for(int i=s.length()-1;i>=0;i--)
        {

            sb.append(s.charAt(i));
        }
        return sb;
    }


    public static void main(String[] args) {
        
        StringBuilder ans=reverse2("Ayush is here");
        System.out.println(ans);
    }
    
}
