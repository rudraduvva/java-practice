import java.util.Scanner;
public class Armstrong{
public static void main(String args[])
{
Scanner sc=new Scanner(System.in);
int n=sc.nextInt();
int original=n;
int temp=n;
int count=0;
while(temp>0)
{
count++;
temp=temp/10;
}
temp=n;
int sum=0,r;
while(n>0)
{
r=n%10;
sum+=Math.pow(r,count);
n=n/10;
}
if(sum==original)
System.out.println("Armstrong Number");
else
System.out.println("Not Armstrong Number");
}}