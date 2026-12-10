/*
    Name : Pongsapt Tonngern 
    Student ID : 692115030 
    Email : 692115030@cmu.ac.th
*/

// package Assignment1;

import java.util.Scanner;
import java.util.StringTokenizer;
import java.util.Vector;
import java.io.File;
import java.io.FileNotFoundException;


public class P1 {
    public static void main(String[] args) throws FileNotFoundException{
        
        if (args.length != 2 || (
            !args[0].equals("-n") && 
            !args[0].equals("-f") && 
            !args[0].equals("-l"))
        ){
            System.out.println("Usage: java P1 <-n|-f|-l> <csv file>");
            return;
        }

    
        File file = new File(args[1]);
        int count = 7;
        Vector<Student> students = new Vector<>();

        try(Scanner sc = new Scanner(file, "UTF-8")){

            while (sc.hasNextLine()) {

                String line = sc.nextLine();
                StringTokenizer tokenizer = new StringTokenizer(line, ",");

                if(count != 0){
                    count--;
                } 
                else{
                    // System.out.println(index + 1 + ". " + line);
                    // index++;


                    if(tokenizer.hasMoreTokens()){
                        int index = Integer.parseInt(tokenizer.nextToken().trim());
                        // System.out.print("Index " + index);
                        
                        
                        // Student ID
                        if(tokenizer.hasMoreTokens()){
                            String studentID = tokenizer.nextToken().trim();
                            // System.out.print(" " + studentID);

                            // Firstname 
                            if(tokenizer.hasMoreTokens()){
                                String firstName = tokenizer.nextToken().trim();
                                // System.out.print(" " + firstName);
                                
                                // Lastname 
                                if(tokenizer.hasMoreTokens()){
                                    String lastName = tokenizer.nextToken().trim();
                                    // System.out.println(" " + lastName);

                                    Student studentInfo = new Student(studentID, firstName, lastName);
                                    students.add(studentInfo);
                                }
                            }
                        }
                    }
                }
            }
        }

        switch (args[0]) {
            case "-n":
                sortByStudentID(students);
                showStudent(students);
                break;

            case "-f":
                sortByFirstName(students);
                showStudent(students);
                break;
            
            case "-l": 
                sortByLastName(students);
                showStudent(students);
                break;
        
            default:
                break;
        }
    }

    public static void showStudent(Vector<Student> students){
        for(int i = 0; i < students.size(); i++){
            Student student = students.get(i); // get each student info per index in the loop 
            System.out.printf("%s %s %s%n",
                student.getStudentID(), 
                student.getFirstName(), 
                student.getLastName()
            );
        }
    }

    public static void sortByStudentID(Vector<Student> students) {
        for (int i = 0; i < students.size(); i++) {
            for (int j = 0; j < students.size() - i - 1; j++) {
                Student left = students.get(j);
                Student right = students.get(j + 1);

                if (Long.parseLong(left.getStudentID())
                        > Long.parseLong(right.getStudentID())) {
                    students.set(j, right);
                    students.set(j + 1, left);
                }
            }
        }
    }

    public static void sortByFirstName(Vector<Student> students){
        for(int i = 0; i < students.size(); i++){
            for(int j = 0; j < students.size() - i - 1 ; j++){
                
                Student left = students.get(j);
                Student right = students.get(j+1);

                if(left.getFirstName()
                    .compareTo(right.getFirstName()) 
                    > 0){
                    // Student temp = left;
                    students.set(j, right);
                    students.set(j+1, left);
                }
            }
        }
    }    

    public static void sortByLastName(Vector<Student> students){
        for(int i = 0; i < students.size(); i++){
            for(int j = 0; j < students.size() - i - 1 ; j++){
                
                Student left = students.get(j);
                Student right = students.get(j+1);

                if(left.getLastName()
                    .compareTo(right.getLastName()) 
                    > 0){
                    // Student temp = left;
                    students.set(j, right);
                    students.set(j+1, left);
                }
            }
        }
    }    


}
