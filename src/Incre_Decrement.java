public class Incre_Decrement {
    public static void main(String[]args){
       int a=1;
      int b=a++ + ++a + a-- + --a;
       System.out.println("a="+a+"    " +"b"+b);

          int x=10;
          int y=20;
          if(++x >10 || ++y>20){
              System.out.println("x"+x +" "+"y"+y);
          }
          else{
              System.out.println("x"+x +" "+"y"+y);

          }

        int i =0;
          i++;
        System.out.println(i);
          i++;
          i++;
        System.out.println(i);


        int s=1;
        ++s;
        s++;
        ++s;
        System.out.println(s);
        int u = s++ + --s + ++s + s--;
        System.out.println(u);

    }
}
