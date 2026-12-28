import java.util.Scanner;
public class Leap_year {
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a Year : ");
        int year = sc.nextInt();
        if((year % 4 ==0 && year % 100 !=0) || (year %  400==0))
        {
           System.out.printf("Leap year %d" , year);
        }
        else{
        System.out.printf("Not a Leap year %d " , year );
    }
    }
}
