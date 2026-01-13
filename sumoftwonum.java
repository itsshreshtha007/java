import java.util.Scanner;
 public class sumoftwonum
{
    public static void main (String args[])
    {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter the first no.");
        int a=sc.nextInt();
        System.out.println("enter the second no.");
        int b=sc.nextInt();
        int c=a+b;
        System.out.println("the sum is:");
        System.out.println(c);
    }
}