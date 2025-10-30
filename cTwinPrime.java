import java.util.Scanner;

class TwinPrime {
    // Method to check if a number is prime
    boolean isPrime(int num) {
        if (num < 2) {
            return false;
        }
        for (int i = 2; i <= Math.sqrt(num); i++) {
            if (num % i == 0) {
                return false;
            }
        }
        return true;
    }
    // Method to show twin prime numbers between low and upr
    void show(int low, int upr) {
        System.out.println("Twin Prime numbers between " + low + " and " + upr + ":");
        for (int i = low; i <= upr - 2; i++) {
            if (isPrime(i) && isPrime(i + 2)) {
                System.out.println(i + " " + (i + 2));
            }
        }
    }
}

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter lower limit: "); 
        int low = sc.nextInt();
        System.out.print("Enter upper limit: "); 
        int upr = sc.nextInt();
        
        TwinPrime ob1 = new TwinPrime();
        ob1.show(low, upr);
    }
}


/*
Twin Prime are the prime numbers whose difference is 2 such as (3, 5), (5, 7), (11, 13). 
Write a program to display all twin prime numbers from 1 to n. 
Where n is the last range that is to be inputted by the user. 
Methods to be created are: 
• isPrime() – method which will check whether the number is prime or not. 
• show() – which will print the twin prime numbers and will call the prime() method. 
• main() – which will call the show() method.
--------------------------------------------------------------------------------------------
The Twin Prime numbers are the two Prime numbers having a difference of 2 between both of them. 
A prime having a prime gap of two is referred to as a twin prime. 
The twin prime term is used for a pair of twin primes. 
The twin primes are also known as prime pair or prime twin. 
The pair (2, 3) is generally not considered as a pair of twin prime because 2 is the only even prime, and the 
pair is the only pair of prime numbers that differ from one. 
 
Let's take some examples of Twin Prime numbers. 
The pair (3, 5) is a pair of Twin Primes numbers because the difference between both the numbers is 2. 
The pair (3, 7) is not a pair of Twin Primes number because the difference of both the numbers is not 2. 
The pair (71, 73) is a pair of Twin Primes numbers because the difference between both the numbers is 2. 
*/