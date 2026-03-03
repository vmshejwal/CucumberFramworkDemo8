package day4;

public class NestedIfElse
{
    public static void main (String args[])
    {

        int person_age=15;
        if(person_age>=18)
        {
            System.out.println("Elegible for Vote");
        }
        else
        {
            System.out.println("Not Elegible for Vote");
        }

        int num=11;
        if(num%2==0)
        {
            System.out.println("Even Number");
        }
        else
        {
            System.out.println("Odd Number");
        }

        int number=0;
        if(number>0)
        {
            System.out.println("Positive Number");
        }
        else if (number<0)
        {
            System.out.println("Negative Number");
        }
        else
        {
            System.out.println("Zero Number");
        }


    }

    }
