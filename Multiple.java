interface Father
{
void fatherProperty();
}
interface Mother
{
void motherProperty();
}
class Child implements Father,Mother
{
 public void fatherProperty(){

 System.out.println("Father has a car");}

public void motherProperty()
{
System.out.print("Mother has a house");}
}
public class Multiple
{
public static void main(String args[])
{
Child c=new Child();
c.fatherProperty();
c.motherProperty();
}
}