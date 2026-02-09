package Constructors;

class Rectangl {
    double length;
    double width;

    Rectangl() {
        length = 1.0;
        width = 1.0;
        System.out.println("Default constructor");
    }

    Rectangl(double side) {
        this.length = side;
        this.width = side;
        System.out.println("Square");
    }

    Rectangl(double length, double width) {
        this.length = length;
        this.width = width;
        System.out.println("Rectangle");
    }

    double area() {
        return length * width;
    }

    void display() {
        System.out.println("Length: " + length + ", Width: " + width + ", Area: " + area());
    }
}

public class Rectangle {
    public static void main(String[] args) {
       
        Rectangl r1 = new Rectangl();
        r1.display();

        Rectangl r2 = new Rectangl(5);
        r2.display();

        Rectangl r3 = new Rectangl(4, 6);
        r3.display();
    }
}
