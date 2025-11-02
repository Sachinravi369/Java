class lab2
{
int clno;
String studname;
int engmark,mathsmark,totalmark;

lab2(int a, String b, int c,int d)
{
clno=a;
studname=b;
engmark=c;
mathsmark=d;
totalmark=c+d;
}
void display()
{ 
    System.out.println("The details of student are");
    System.out.println(clno +" "+ studname +" "+engmark+" "+ mathsmark+" "+totalmark);
}
public static void main(String args[])
{ 
    if (args.length>3)
    {
        lab2 st1=new lab2(Integer.parseInt(args[0]),args[1],Integer.parseInt(args[2]),Integer.parseInt(args[3]));
        st1.display();
    }
else
    System.out.println("Reexecute by providing 4 arguments");
}
}