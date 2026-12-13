public class ReverseEachWord {
    

    public static StringBuilder reverse(String s)
    {
        StringBuilder sb=new StringBuilder();
        int start=0;
        for(int i=0;i<s.length();i++)
        {
            char c=s.charAt(i);
            if(c==' ')
            {
                sb.append(" ");
                start=sb.length();
            }
            else
            {
                sb.insert(start, c);
            }
        }
        return sb;
    }

    public static void main(String[] args) {
        
        StringBuilder ans=reverse("Ayush is here");
        System.out.print(ans);
    }
}
