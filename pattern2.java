import java.util.Scanner;

public class pattern2
{
 public static void main(String args[])
{
  Scanner sc=new Scanner(System.in);
  System.out.println("enter the no.:");
  int n=sc.nextInt();
  int m=sc.nextInt();

   int i=0;
 int j=0;


  for(i=1;i<=n;i++)
{
     for(j=1;j<=m;j++)
      { if(i==1||j==1||i==n|j==m)
         System.out.print("*");
       else
        System.out.print(" ");
}
          System.out.println();
}
}
}