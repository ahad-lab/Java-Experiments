import java.util.Scanner;

class Average {
    void calculateAverage(double num1, double num2, double num3) {
        double avg = num1 + num2 + num3 / 3.0;  // use 3.0 for correct decimal result
        System.out.println("Average: " + avg);
    }
}

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter first number: ");
        double a = sc.nextDouble();
        System.out.print("Enter second number: ");
        double b = sc.nextDouble();
        System.out.print("Enter third number: ");
        double c = sc.nextDouble();
        

        Average ob1 = new Average();
        ob1.calculateAverage(a, b, c);
    }
}


/* 
Print the average of three numbers entered by user by creating a 
class named 'Average' which has a method to calculate and print the average.
*/