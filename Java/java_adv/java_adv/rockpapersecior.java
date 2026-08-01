import java.util.Scanner;  
import java.util.Random;   
public class rockpapersecior {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Random rn = new Random();

        System.out.println("enter  0 for rock , 1 secoior , 2 for paper");
        int user = sc.nextInt();

        int computer = rn.nextInt(3);

        System.out.println(" computer choice is :"+ computer);
         // 0,1,2

         if(user==computer)
         {
            System.out.println(" its a draw");
         }
         else if( user == 0 && computer==1 || user == 1 && computer == 2 || user ==2 && computer ==0 )
         {
            System.out.println("user win ");
         }
         else
         {
            System.out.println("computer win");
         }
        sc.close();
    }
}
