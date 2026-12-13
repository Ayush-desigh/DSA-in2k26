package String;

public class reverseWordInAString151 {

    
    public static String reverse(String s)
    {
        StringBuilder normal=new StringBuilder();
        StringBuilder word=new StringBuilder();

        for(int i=0;i<s.length();i++)
        {
            char c=s.charAt(i);
            if(c==' ')
            {
                if(normal.length()>0)
                {
                    if(word.length()>0)
                    {
                        word.insert(0," ");
                    }
                    word.insert(0, normal);
                normal.setLength(0);
                }
                
            }
            else
            {
                normal.append(c);
            }

        }
        if(normal.length() > 0)
{
    if(word.length() > 0)
    {
        word.insert(0," ");
    }

    word.insert(0, normal);
}
        return word.toString();

    }

    public static void main(String[] args) {
        
        String ans=reverse("Ayush is a boy");
        System.out.println(ans);
    }
}
