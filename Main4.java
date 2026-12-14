import java.util.Scanner;
import java.util.LinkedList;
public class Main4
{
public static void main(String args[])
{
Scanner sc=new Scanner(System.in);
LinkedList<Integer> list=new LinkedList<Integer>();
int n=sc.nextInt();
for(int i=0;i<n;i++)
{
list.add(sc.nextInt());
}
System.out.println(list);
int updateIndex=sc.nextInt();
int newValue=sc.nextInt();
list.set(updateIndex,newValue);
System.out.println(list);
int deleteIndex=sc.nextInt();
list.remove(deleteIndex);
System.out.println(list);
}}