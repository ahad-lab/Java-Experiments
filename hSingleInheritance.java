// Parent class 
class Animal { 
    // Method to be overridden 
    public void sound() { 
        System.out.println("Animal makes a sound"); 
    } 
     
    public void eat() { 
        System.out.println("Animal eats food"); 
    } 
} 

// Child class inheriting from Animal 
class Dog extends Animal { 
    // Overriding the sound() method 
    @Override 
    public void sound() { 
        System.out.println("Dog barks"); 
    } 
     
    // You can add extra methods specific to Dog 
    public void breedInfo() { 
        System.out.println("Breed: Labrador"); 
    } 
}

public class Main { 
    public static void main(String[] args) { 
        // Create object of Dog class 
        Dog dog = new Dog(); 
 
        // Call overridden method 
        dog.sound();  // Will call Dog's version 
 
        // Call inherited method 
        dog.eat();    // Inherited from Animal 
 
        // Call Dog-specific method 
        dog.breedInfo(); 
    } 
}

/*
WAP to perform a single inheritance on two classes and 
also incorporating the concept of method overriding. 
*/