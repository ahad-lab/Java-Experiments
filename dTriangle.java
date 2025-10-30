class Triangle {
    // Instance variables for sides
    double a, b, c; 

    // Parameterized constructor
    Triangle(double side1, double side2, double side3) {
        a = side1;
        b = side2;
        c = side3;
    }

    // Calculate perimeter
    double getPerimeter() {
        return a + b + c;
    }

    // Calculate the area using Heron's formula
    double getArea() {
        double s = getPerimeter() / 2; // semi-perimeter
        return Math.sqrt(s * (s - a) * (s - b) * (s - c));
    }

    // Display the area & perimeter 
    public void display() { 
        System.out.println("Perimeter of triangle: " + getPerimeter()); 
        System.out.println("Area of triangle: " + getArea()); 
    }
}

public class Main {
    public static void main(String[] args) {
        // Creating Triangle object with sides
        Triangle ob1 = new Triangle(3, 4, 5);
        ob1.display();
    }
}


/*
WAP to print the area and perimeter of a triangle by creating a class 
named 'Triangle' with a Parameterized constructor having the three sides 
as its parameters.
---------------------------------------------------------------------------------
Constructors are used to assign initial values to instance variables of the class. 
A default constructor with no arguments will be called automatically by the JVM. 
Constructor is always called by new operator. Constructors are declared just like 
as we declare methods, except that the constructor doesn‘t have any return type. 
Constructor can be overloaded provided they should have different arguments 
because JVM differentiates constructors on the basis of arguments passed in 
the constructor.
*/