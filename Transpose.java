import java.util.Scanner;
public class Transpose
{
public static void main(String args[])
{
Scanner sc=new Scanner(System.in);
int r1=sc.nextInt();
int c1=sc.nextInt();
int i,j;
int a[][]=new int[r1][c1];
for(i=0;i<r1;i++)
{
for(j=0;j<c1;j++)
{
 a[i][j]=sc.nextInt();
}
}
for(i=0;i<r1;i++)
{
for(j=0;j<c1;j++)
{
System.out.println(a[j][i]+" ");
}
}}}