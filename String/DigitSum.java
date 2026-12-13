package String;

public class DigitSum {

    public static void main(String[] args) {
        String s="hy675311gh78";
        System.out.println("Digit sum "+getDigitSum(s));

    }

    public static int getDigitSum(String s)
    {

        int ans=0;
        for(int i=0;i<s.length();i++)
        {
            char c=s.charAt(i);
            if(c>='0' && c<='9')
            {
                ans+=c-48;
            }
        }

        return ans;
    }
    
}
