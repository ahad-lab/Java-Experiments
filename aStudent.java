class aStudent {
    String name;
    int roll_no;
}

public class Main {
    public static void main(String[] args) {
        aStudent ob1 = new aStudent();
        ob1.roll_no = 2;
        ob1.name = "John";
        System.out.println("Name: " + ob1.name);
        System.out.println("Roll No: " + ob1.roll_no);
    }
}


/*
Create a class named 'Student' with String variable 'name' and 
integer variable 'roll_no'. Assign the value of roll_no as '2' 
and that of name as "John" by creating an object of the class Student.
-----------------------------------------------------------------------
public class Student {
    public void identity(String x, int y) 
    { 
        String name = x; 
        int roll_no = y; 
        System.out.println("Name: "+ name); 
        System.out.println("Roll No: " + roll_no); 
    } 

    public static void main(String[] args) 
    {  
        Student st = new Student(); 
        st.identity("John", 2); 
    } 
} 
*/