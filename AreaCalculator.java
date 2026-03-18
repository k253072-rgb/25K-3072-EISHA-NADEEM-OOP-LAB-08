package LabTask08;
interface Shape{
    abstract double calculateArea();
}
class Circle implements Shape{
    double radius;
    Circle(double radius){
        this.radius = radius;
    }
    public double calculateArea(){
        return (3.142 * radius * radius);

    }
}
class Rectangle implements Shape{
    double length;
    double height;
    Rectangle(double length, double height){
        this.length = length;
        this.height = height;
    }
    public double calculateArea(){
        return length * height;
    }
}
public class AreaCalculator {
    public static void main(String[] args){
        Shape s1 = new Circle(2);
        System.out.println("Area of Circle: " + s1.calculateArea());
        Shape s2 = new Rectangle(3, 6);
        System.out.println("Area of Rectangle: " + s2.calculateArea());
    }
}
