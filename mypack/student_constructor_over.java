package mypack;

public class student_constructor_over {
    int clno, mark,grace,total;
    String name;
   public student_constructor_over(int a, String b, int c){
        clno=a;
        name=b;
        mark=c;
        grace=0;
        total=c;
    }
    public student_constructor_over(int a, String b, int c, int d){
        clno=a;
        name=b;
        mark=c;
        grace=d;
        total=c+d;
    }
    public void display(){
        System.out.println("The details of student are\nclno\tname\tmark\tgrace\ttotal");
        System.out.println(clno +"\t"+ name +"\t"+mark+"\t"+ grace+"\t"+total);
    }
}
