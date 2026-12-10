/*
    Name : Pongsapt Tonngern 
    Student ID : 692115030 
    Email : 692115030@cmu.ac.th
*/

// package Assignment1;


public class Student {

    // private fields 
    private String studentID;
    private String firstName;
    private String lastName;

    // constructor
    public Student(String studentID, String firstName, String lastName){
        this.studentID = studentID;
        this.firstName = firstName;
        this.lastName = lastName;
    }

    // getter method 
    public String getStudentID(){
        return studentID;
    }
    public String getFirstName(){
        return firstName;
    }
    public String getLastName(){
        return lastName;
    }


}
