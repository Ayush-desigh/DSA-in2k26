package String;

import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;

public class Passwordgenerator {


    public static void main(String[] args) {
        
        System.out.println(generator());
    }

    public  static String generator()
    {
        SecureRandom sc=new SecureRandom();
        int min=8;
        int max=20;
        int length=min+sc.nextInt(max-min+1);
        String lower="abcdefghijklmnopqrs";
        String upper="ABCDEFGHIJKLMNOPQRSTUVWXYZ";
        String digit="0123456789";
        String special="!@#$%^&*()_+";

        List<Character> pwd=new ArrayList<>();
        pwd.add(lower.charAt(sc.nextInt(lower.length()))); 
        pwd.add(upper.charAt(sc.nextInt(upper.length())));
        pwd.add(digit.charAt(sc.nextInt(digit.length())));
        pwd.add(special.charAt(sc.nextInt(special.length())));
        String total=lower+upper+digit+special;
        for(int i=0;i<length-4;i++)
        {
            pwd.add(total.charAt(sc.nextInt(total.length())));
        }
         Collections.shuffle(pwd);
         StringBuilder sb=new StringBuilder();
         for(Character c:pwd)
         {
            sb.append(c);
         }
         return  sb.toString();

    } 
    
}
