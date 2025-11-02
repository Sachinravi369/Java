class lab1
{
int empno;
String empname;
int salary;
lab1(int a, String b, int c)
{
empno=a;
empname=b;
salary=c;
}
void display()
{ System.out.println("The details of employee are");
System.out.println(empno +" "+ empname +" "+salary);
}
public static void main(String args[])
{
lab1 e1=new lab1(1,"Arun Kumar",10000);
e1.display();
}
}