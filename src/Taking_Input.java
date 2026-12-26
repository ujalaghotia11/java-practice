import java.util.Scanner;
public class Taking_Input {
    public static void main(String[]args)
    {
        Scanner sc =new Scanner(System.in);
        System.out.println("Enter a Number1");
        int a = sc.nextInt();
        System.out.println("Enter a Number2");
        int b = sc.nextInt();
        int sum = a+b;
        System.out.println("Sum of Two Number is:" +sum);

    }
}
