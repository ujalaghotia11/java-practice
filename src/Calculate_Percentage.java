import java.util.Scanner;
public class Calculate_Percentage {
    public static void main(String[]args)
    { Scanner sc = new Scanner(System.in);
        System.out.println("Enter 5 subject Marks");
        System.out.println("Out of total marks");
         int n  = sc.nextInt();
         int u = n*5;
        System.out.println("Enter Maths Marks");
        int m =sc.nextInt();
        System.out.println("Enter English Marks");
        int e=sc.nextInt();
        System.out.println("enter Hindi Marks");
        int h=sc.nextInt();
        System.out.println("Enter Computer Marks");
        int c=sc.nextInt();
        System.out.println("Enter Science Marks");
        int s=sc.nextInt();
        double Percentage = (m+e+h+c+s)*100.0/u;
        System.out.println("The Percentage is:" +Percentage);
    }
}
