public class Quicksort
{
static void sort(int a[],int low,int high)
{
int i=low,j=high;
if(i>=j)
return;
int pivot=a[(low+high)/2];
while(i<=j)
{
while(a[i]<pivot)
i++;
while(a[j]>pivot)
j--;
if(i<=j)
{
int temp=a[i];
a[i++]=a[j];
a[j--]=temp;
}}
sort(a,low,j);
sort(a,i,high);
}
public static void main(String args[])
{
int a[]={10,40,20,25,30};
sort(a,0,a.length-1);
for(int x:a)
System.out.println(x+" ");
}
}