public class Main {
   public static void main() {
       //Rectangle Object
        Rectangle rectangle = new Rectangle(5.0, 3.0);

        //Circle Object
        Circle circle = new Circle(4.0);


        double areaOfRectangle = ShapeMetricCalculator.calculateRectangleArea(rectangle);

        double areaaOfCircle = ShapeMetricCalculator.calculateCircleArea(circle);

        System.out.println("Area of Rectangle: " + areaOfRectangle);
        System.out.println("Area of Circle: " + areaaOfCircle);
    }
}