package lab02;

import java.util.Scanner;
import java.util.Vector;

// create a method linear search and return true if it found, otherwise return false.
public class LinearSearch {
    public static void main(String[] args) {

        // create a vector type integer 
        Vector<Integer> numbers = new Vector<>();

        // insert 5 items 
        numbers.add(10);
        numbers.add(20);
        numbers.add(30);
        numbers.add(40);
        numbers.add(50);
        
        // System.out.println("vector " + numbers ); // [10, 20 ,30, 40, 50]
        Scanner sc = new Scanner(System.in); 

        System.out.print("Target : ");
        int target = sc.nextInt();

        System.out.println(linearSearch(numbers, target));
        sc.close();
    }

    public static boolean linearSearch(Vector<Integer> vec, int target){

        for(int i = 0; i < vec.size(); i++){
            if(vec.get(i) == target){
                return true; // Found target
            }
        } 
        return false;
    } 
}
