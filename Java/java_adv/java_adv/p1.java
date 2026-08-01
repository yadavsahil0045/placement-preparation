
class Shape {
    public double getArea() {
        return 0;
    }
}


class Rectangle extends Shape {
    private double width;
    private double height;

    public Rectangle(double width, double height) {
        this.width = width;
        this.height = height;
    }

   
    @Override
    public double getArea() {
        return width * height;
    }
}


public class p1 {
    public static void main(String[] args) {
        Rectangle myRect = new Rectangle(12.5, 4.0);
        
        System.out.println("Rectangle Area: " + myRect.getArea());
    }
}