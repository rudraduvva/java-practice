import java.util.Scanner;
public class Main7
{
public static void main(String args[])
{
String name=args[0];
int m1=Integer.parseInt
(args[1]);
int m2=Integer.parseInt
(args[2]);
int m3=Integer.parseInt
(args[3]);
int total=m1+m2+m3;
int avg=total/3;
if(avg>=90)
{
System.out.print("Grade A");
}
else if(avg>=75)
{
System.out.print("Grade B");
}
else if(avg>=60)
{
System.out.print("Grade C");
}
else if(avg>=40)
{
System.out.print("Grade D");
}
else
System.out.print("fail");
}}