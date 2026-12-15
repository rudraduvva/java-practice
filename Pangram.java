import java.util.Scanner;
public class Pangram
{
public static void main(String args[])
{
Scanner sc=new Scanner(System.in);
String s=sc.nextLine();
s=s.toLowerCase();
int i;
boolean letters[]=new boolean[26];
for(i=0;i<s.length();i++)
{
char ch=s.charAt(i);
if(ch>='a' && ch<='z')
{
 letters[ch - 'a']=true;}}
boolean isPangram=true;
for(i=0;i<26;i++)
{
if(!letters[i])
{isPangram=false;
break;
}}
if(isPangram)
System.out.println("Pangram");
else
System.out.println("Not Pangram");
}}