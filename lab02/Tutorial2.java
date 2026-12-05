/*
    Name : Pongsapt Tonngern 
    Student ID : 692115030 
    "I wrote this code myself and did not use generative AI to produce any part of it"
*/

package lab02;

import java.io.File;
import java.util.Scanner;
import java.util.StringTokenizer;
import java.io.FileNotFoundException;

public class Tutorial2 {
    public static void main(String[] args) throws FileNotFoundException {
        Scanner sc = new Scanner(System.in);

        // Array of each columns
        double col1[] = new double[100];
        double col2[] = new double[100];

        // Output state
        int count = 0; // how many rows you have stored
        double sumCol1 = 0;
        double sumCol2 = 0;

        File file = new File("./lab02/data.csv");

        try (Scanner in = new Scanner(file)) {
            while (in.hasNextLine()) {
                String line = in.nextLine();

                // System.out.println(count+1 + ". " + line);
                // count++;
                StringTokenizer tokenizer = new StringTokenizer(line, ",");

                if (tokenizer.hasMoreTokens()) {
                    double firstColumn = Double.parseDouble(tokenizer.nextToken().trim());
                    // System.out.println("Column 1: " + firstColumn);

                    if (tokenizer.hasMoreTokens()) {
                        double secondColumn = Double.parseDouble(tokenizer.nextToken().trim());

                        col1[count] = firstColumn;
                        col2[count] = secondColumn;
                        // System.out.printf("Column 1: %-4s | Column 2: %s\n", col1[count],
                        // col2[count]);

                        sumCol1 += col1[count];
                        sumCol2 += col2[count];
                        count++;

                    }
                    // System.out.println();
                }

            }
            // Data summary
            System.out.printf("Read %d rows from data.csv\n", count);
            System.out.printf("Sum of column 1: %.2f\n", sumCol1);
            System.out.printf("Sum of column 2: %.2f\n", sumCol2);

            // Search
            
            while(true){
                System.out.print("Search for (press Enter to finish): ");
                String searchNum = sc.nextLine();

                // if there is no input
                if(searchNum.isEmpty()){
                    break;
                }

                // string -> double
                double target = Double.parseDouble(searchNum);

                // Found in column 1 
                int row = linearSearch(col1, count, target);
                if(row >= 0){
                    System.out.printf("%.2f found in column 1, row %d\n", col1[row], row + 1);
                    continue;
                }

                // Found in column 2
                row = linearSearch(col2, count, target);
                if(row >= 0){
                    System.out.printf("%.2f found in column 2, row %d\n", col2[row], row + 1);
                    continue;
                }

                // Not found 
                if(row < 0){
                    System.out.printf("%.2f not found\n",target);
                    continue;
                }
            }
        
        }
        sc.close();
    }

    public static int linearSearch(double[] arr, int count, double target) {
        for (int i = 0; i < count; i++) { // count = 50 
            // Found
            if(arr[i] == target){
                return i; // row 
            }
        }
        // Not found 
        return -1;
    }
}
