public class JavaProgramming {
    public static void main(String[] args)
    {
        String name="raceca";
        String reversed="";
        for(int i=name.length()-1;i>=0;i--)
        {
            reversed +=name.charAt(i);
        }
        System.out.println("Original: "+name);
        System.out.println("Reversed: "+reversed);

        if(name.equalsIgnoreCase(reversed))
        {
            System.out.println("It is palindrome: ");
        }
        else
        {
            System.out.println("It is not palindrome: ");
        }
    }

}
