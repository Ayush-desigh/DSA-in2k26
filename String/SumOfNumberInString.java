package String;

public class SumOfNumberInString {
    

    public static void main(String[] args) {
        
        String s="abc123d80f456de100";
        int sum=0;
        int num=0;

        for(int i=0;i<s.length();i++)
        {
            char c=s.charAt(i);
            if(c>='0' && c<='9')
            {
                num=num*10+(c-48);
            }
            else
            {
                sum+=num;
                num=0;
            }
        }

        System.out.println("Number Sum in String "+(sum+num));
    }
}
