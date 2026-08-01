public class methods_in_j {

    int logic(int a, int b)
    {
        return a + b;
    }
    public static void main(String[] args) 
    {
        methods_in_j obj = new methods_in_j();
        int result = obj.logic(5, 10);
        System.out.println("The sum is: " + result);
    }
    
}