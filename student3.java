import java.io.*;
class student3
{
    int clno;
    String studname;
    int marks;

void accept(int a, String b, int c)
{
    clno=a;
    studname=b;
    marks=c;
}
void display()
{ 
    System.out.println(clno +"\t"+ studname +"\t"+marks);
}
public static void main(String args[])
{ 
    int a1,c1,i;
    String b1;
    student3 s[]=new student3[10];
    System.out.println("Enter details( class no, name and marks)of 10 students");
    InputStreamReader i1=new InputStreamReader(System.in);
    BufferedReader b=new BufferedReader(i1);
    for(i=0;i<3;i++)
    {
        try
        {
            a1=Integer.parseInt(b.readLine());
            b1=b.readLine();
            c1=Integer.parseInt(b.readLine());
            s[i]=new student3();
            s[i].accept(a1,b1,c1);
        }
        catch(Exception tt)
        { 
            System.out.println(tt);
        }
    }
    System.out.println("Classno\tName\tMarks");
    for(i=0;i<3;i++)
        s[i].display();
}
}