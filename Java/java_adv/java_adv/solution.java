import java.util.Scanner;

public class solution {

    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        int i = scan.nextInt();

        scan.nextLine(); // Consume the newline character after the integer input
        String s = scan.nextLine();
        Double d =scan.nextDouble();
        // Write your code here.
        System.out.println("Int: " + i);
        System.out.println("String: " + s);
        System.out.println("Double: " + d);
        scan.close();
       
    }
}