class Volume {

    // Method to calculate volume of Cube
    void volume(double side) {
        double v = side * side * side;
        System.out.println("Volume of Cube: " + v);
    }

    // Method to calculate volume of Cuboid
    void volume(double length, double width, double height) {
        double v = length * width * height;
        System.out.println("Volume of Cuboid: " + v);
    }

    // Method to calculate volume of Sphere
    void volume(float radius) {
        double v = (4.0 / 3) * Math.PI * radius * radius * radius;
        System.out.println("Volume of Sphere: " + v);
    }

    public static void main(String[] args) {
        Volume v = new Volume();

        // Cube with side 5
        v.volume(5);

        // Cuboid with length=4, width=5, height=6
        v.volume(4, 5, 6);

        // Sphere with radius 3
        v.volume(3f);
    }
}


/*
WAP to print the volume of a Cube, Cuboid, and Sphere by using 
the concept of Method Overloading. Create a class named ‘Volume’.
--------------------------------------------------------------------------
In Java it is possible to define two or more methods within the same class 
that share the same name, as long as their parameter declarations are 
different. When this is the case, the methods are said to be overloaded, 
and the process is referred to as method overloading. 
Method overloading is one of the ways that Java implements polymorphism. 
*/
