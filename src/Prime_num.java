import java.util.Scanner;
public class Prime_num {
    static void main(String[] args)
    {
        System.out.println("Enter a Number : ");
        Scanner sc = new Scanner(System.in);

         boolean r =false ;
        int n = sc.nextInt();
        if(n==2 )
        {
            System.out.println("prime");
        }
        else if(n%2==0 || n<=1){
            System.out.println("not prime");
        }
       else {

           for(int i=3 ; i <= n/i; i+=2)
           {
               if(n%i==0)
               {
                   r=true;
                   break;
               }

           }
           if(r){
                System.out.println("not prime");}
           else {
                System.out.println(" prime");
            }

        }


    }
}
