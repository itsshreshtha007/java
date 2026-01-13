import java.util.Scanner;

public class pattern9
{
 public static void main(String args[])
{
  Scanner sc=new Scanner(System.in);
  System.out.println("enter the no.:");
  int n=sc.nextInt();
   int i=0;
 int j=0;
int x=1;
for(i=1;i<=n;i++)
{
 for(j=1;j<=i;j++)
 {   System.out.print(x);
     x++;
}
  System.out.println();
}
}
}