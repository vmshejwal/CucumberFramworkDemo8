package day4;

public class ForLoop
{
    public static void main (String args[])
    {
        for (int i=1;i<=10;i++)
        {
            System.out.println(i);
        }

        int a[]={1,2,33,4,56,3,67,87,98,65,12,11};
       int y= a.length;
        System.out.println(y);

        for(int i=0;i<=(y-1);i++)
        {
            if(a[i]%2!=0)
            {
                System.out.println("Odd Number Is"+" "+a[i]);
            }
        }

        for(int m:a)
        {
            System.out.println("Array Value"+" "+m);
        }

        int z[][]={{10,20,90},{30,40,80},{50,60,89},{70,80,77},{90,100,77},{110,120,99}};
        int o=z.length;
        System.out.println(o);
        int n=z[0].length;
        System.out.println(n);

        for(int r=0;r<=(o-1);r++)
        {
            for(int c=0;c<=(n-1);c++)
            {
                System.out.print(z[r][c]+" ");
            }
            System.out.println();

        }

        for(int arr[]:z)
        {
            for(int v:arr)
            {
                System.out.print(v+" ");
            }
            System.out.println();
        }


    }
}
