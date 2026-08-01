
import java.util.Scanner;

public class conditionals {
    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);

        System.out.println("enter age :");
        int a = sc.nextInt();

      /*   if(a>18)
        {
            System.out.println("you are eligibble");

        }else
        {
            System.out.println("you are not eligible");
        } */


            /* 

            if(a>18)
            {
                System.out.println("eligible");
            }
            else if(a==18)
            {
                System.out.println("you are exactly 18 (eligible)");
            }
            else {
                System.out.println("not eligible");
            }


            */

            // switch-case

            switch(a)
            {
                case 18 -> System.out.println("eligible");

                case 23 -> System.out.println("exactly 18 (eligible)");
                case 12 -> System.out.println("not eligible");
                default ->                     {
                    {
                        System.out.println("invalid input");
                    }
                    sc.close();
            }
            }
    }
}
