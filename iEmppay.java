package Employee;
// import Employee.Emp; // Import the Employee package & Emp class

public class Emppay {
    public static void main(String[] args) {
        // Create an employee object 
        Emp e = new Emp("Alice Johnson", 101, "Full-time", 30000, 2000, 1500); 
        e.calculateSalary(); // Perform salary calculation 
        e.display(); // Display payroll 
    }
}
