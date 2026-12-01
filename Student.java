public class Student {

    // Attributes
    String name;
    String studentID;
    String email;

    // Constructor
    public Student(String name, String studentID, String email) {
        this.name = name;
        this.studentID = studentID;
        this.email = email;
    }

    // Method to display student details
    public void displayDetails() {
        System.out.println("Name: " + name);
        System.out.println("Student ID: " + studentID);
        System.out.println("Email: " + email);
    }
}
    
