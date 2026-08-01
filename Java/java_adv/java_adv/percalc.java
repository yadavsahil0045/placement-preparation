import java.util.Scanner;
public class percalc {
    public static void main(String [] args)
    {
        Scanner sc = new Scanner(System.in);

        System.out.println("enter marks of subjects out of 100 :");

        System.out.println("enter marks of sub1");
        int sub1 = sc.nextInt();

        System.out.println("enter marks of sub2");
        int sub2 = sc.nextInt();

        System.out.println("enter marks of sub3");
        int sub3 = sc.nextInt();

        System.out.println("enter marks of sub4");
        int sub4 = sc.nextInt();

        System.out.println("enter marks of sub5");
        int sub5 = sc.nextInt();

        float avg = ((sub1 + sub2 + sub3 + sub4 + sub5) / 500f) * 100;

        System.out.println("average is :"+ avg);

        sc.close();
    }
}
