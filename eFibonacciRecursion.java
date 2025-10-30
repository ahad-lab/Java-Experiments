import java.util.Scanner;

class FibonacciRecursion {

    // Recursive function to calculate nth Fibonacci number
    int fibonacci(int num) {
        // Base Case 
        if (num <= 1) {
            return num;
        } 
        // Recursive Case
        else {
            return fibonacci(num - 1) + fibonacci(num - 2);
        }
    }

    // Show Fibonacci series up to n
    void showFibonacci(int n) {
        System.out.println("Fibonacci series up to " + n + ":");
        for (int i = 0; i < n; i++)  { 
            System.out.print(fibonacci(i) + " "); 
        }
    }
}

class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the range (n): ");
        int n = sc.nextInt();
        sc.close();
        
        // Create object & call showFibonacci
        FibonacciRecursion ob1 = new FibonacciRecursion();
        ob1.showFibonacci(n);
    }
}


/*
WAP to display the Fibonacci series from 1 to n using a recursive function. 
Where n is the last range that is to be inputted by the user.
--------------------------------------------------------------------------
In fibonacci series, next number is the sum of previous two numbers 
for example 0, 1, 1, 2, 3, 5, 8, 13, 21, 34, 55 etc. The first two 
numbers of fibonacci series are 0 and 1. 
*/