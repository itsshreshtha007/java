import java.util.Scanner;
 public class equalgl
 {
    public static void main(String args[])
    {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter the first no.");
        int a=sc.nextInt();
        System.out.println("enter the second no.");
        int b=sc.nextInt();
            if(a==b)
            System.out.println("equal");
         else if(a>b)
            System.out.println("greater");
         else
            System.out.println("lesser");
    }
 }