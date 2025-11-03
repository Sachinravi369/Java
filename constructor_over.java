import java.util.Scanner;
import mypack.student_constructor_over;
public class constructor_over {
    public static void main(String arg[]){
        int clno,mark,grace;
        String name;
        Scanner sc =new Scanner(System.in);
        System.out.println("Enter class no:");
        clno=sc.nextInt();
        System.out.println("Enter name");
        sc.nextLine(); // consume leftover newline
        name=sc.nextLine();
        System.out.println("Enter marks:");
        mark=sc.nextInt();
        System.out.println("Enter grace marks:if nil enter 0");
        grace=sc.nextInt();
        student_constructor_over st1;
        if(grace==0){
            st1=new student_constructor_over(clno,name,mark);
        }
        else{
            st1=new student_constructor_over(clno,name,mark,grace);
        }
        st1.display();
    }
}
