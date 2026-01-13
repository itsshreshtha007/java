import java.util.Scanner;

public class pattern1
{
 public static void main(String args[])
{
  Scanner sc=new Scanner(System.in);
  System.out.println("enter the no.:");
  int n=sc.nextInt();
   int i=0;
 int j=0;


  for(i=1;i<=n;i++)
{
     for(j=1;j<=n;j++)
      {
         System.out.print("*");
       }
          System.out.println();
}
}
}