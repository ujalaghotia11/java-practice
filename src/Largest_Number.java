import java.util.Scanner;
public class Largest_Number {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter first number : ");
        int a = sc.nextInt();
        System.out.print("Enter second number : ");
        int b = sc.nextInt();
        System.out.print("Enter third number : ");
        int c = sc.nextInt();
        if(a>b && a>c){
            System.out.printf("First Number is Largest Number %d ",a);

        }
        else if(b>a && b>c){
            System.out.printf("Second Number is Larger Number %d",b);
        }
        else {
            System.out.printf("Third Number is Largest Number %d",c);
        }

    }
}
