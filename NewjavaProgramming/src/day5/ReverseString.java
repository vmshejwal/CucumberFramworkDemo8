package day5;

import java.util.Arrays;

public class ReverseString
{
    public static void main (String[] args)
    {
        String name= "vaibhav";
        String rev="";

        char arr[]=name.toCharArray();

        System.out.println(Arrays.toString(arr));

        for(int i=arr.length-1;i>=0;i--)
        {
            rev=rev+arr[i];
        }
        System.out.println(rev);

        String s="Selenium";
        String reverse="";

        for(int i=s.length()-1;i>=0;i--)
        {
            reverse=reverse+s.charAt(i);
        }
        System.out.println(reverse);





    }
}
