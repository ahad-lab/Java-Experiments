package Employee; // Package declaration

public class Emp {
    public String name; 
    public int empid; 
    public String category; 
    public double bpay;         // Basic Pay 
    public double hra;          // House Rent Allowance 
    public double da;           // Dearness Allowance 
    public double pf;           // Provident Fund 
    public double allowance;    // Any additional allowance 
    public double grosspay;     // Gross Pay before deductions 
    public double incometax;    // Income Tax 
    public double npay;         // Net Pay after deductions 

    // Constructor to initialize employee details 
    public Emp(String name, int empid, String category, double bpay, double allowance, double incometax) { 
        this.name = name; 
        this.empid = empid; 
        this.category = category; 
        this.bpay = bpay; 
        this.allowance = allowance; 
        this.incometax = incometax; 
    }

    // Method to calculate payroll components 
    public void calculateSalary() { 
        hra = 0.30 * bpay; // 30% of basic pay
        da = 0.40 * bpay; // 40% of basic pay
        pf = 0.12 * bpay; // Assuming 12% PF 
        grosspay = bpay + hra + da + allowance; 
        npay = grosspay - (pf + incometax); 
    } 

    // Method to display all payroll details 
    public void display() { 
        System.out.println("========== Employee Payroll Details =========="); 
        System.out.println("Employee Name  : " + name); 
        System.out.println("Employee ID    : " + empid); 
        System.out.println("Category       : " + category); 
        System.out.println("Basic Pay      : " + bpay); 
        System.out.println("HRA (30%)      : " + hra); 
        System.out.println("DA (40%)       : " + da); 
        System.out.println("Allowance      : " + allowance); 
        System.out.println("PF (12%)       : " + pf); 
        System.out.println("Income Tax     : " + incometax);
        System.out.println("Gross Pay      : " + grosspay); 
        System.out.println("Net Pay        : " + npay); 
        System.out.println("=============================================="); 
    } 
}


/* 
WAP to perform employee payroll processing using packages. 
Create a package Employee. In the package create 2 files: 
    1. Emp.java: Declare the variables name, empid, category, bpay, 
    hra, da, npay, pf, grosspay, incometax, and allowance. Calculate the 
    values in methods. 
    2. Emppay.java.: Create an object e to call the methods to perform 
    and print values. 
The salary is calculated according to the following rules: 
Salary = Basic pay+HRA+DA 
HRA = 30% of basic pay 
DA = 40% of basic pay 
-------------------------------------------------------------------------
Understand Packages in Java:
    - A package is a collection of related classes. 
    - It helps in organizing classes and avoiding name conflicts.
    - You can create your own packages or use built-in ones.
    - We create a package named Employee and put Emp.java inside it.
    - To use the Emp class in Emppay.java, we import the Employee package.
PF = 12% of basic pay 
Income tax = 10% of gross pay   
Npay = Gross pay - (PF + Income tax)
grosspay = bpay + hra + da
*/