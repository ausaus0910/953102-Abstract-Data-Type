package lab03;
/*
 * SE102 Tutorial 3: Sorting
 *
 * Fill in TODO 1 to TODO 5. Compile and run after EACH one.
 * An empty TODO still compiles, but that sort gives the wrong answer.
 *
 * Compile and run (from the folder that has Tutorial3.java):
 *   javac Tutorial3.java
 *   java Tutorial3
 *
 * The program sorts the same 6 numbers four ways and prints the array
 * after every pass, so you can check your hand trace from Part A.
 */

import java.util.Arrays;

public class Tutorial3 {

    public static void main(String[] args) {
        int[] data = {15, 3, 11, 19, 4, 7};
        System.out.println("Start:  " + Arrays.toString(data));

        System.out.println("\n=== Bubble sort ===");
        bubbleSort(copy(data));

        System.out.println("\n=== Selection sort ===");
        selectionSort(copy(data));

        System.out.println("\n=== Insertion sort ===");
        insertionSort(copy(data));

        System.out.println("\n=== Merge sort ===");
        int[] m = copy(data);
        mergeSort(m, 0, m.length - 1);
        System.out.println("Result: " + Arrays.toString(m));
    }

    // Swap the items at index i and index j.
    static void swap(int[] a, int i, int j) {
        // TODO 1: swap a[i] and a[j] using a temp variable (3 lines).
        //         Careful: a[i] = a[j]; a[j] = a[i]; does NOT work. Why?
        int temp = a[i];
        a[i] = a[j]; 
        a[j] = temp;

        // a[i] = a[j]; a[j] = a[i]; does NOT work. 
        // : a[j] will got the same value  so a[j] value still the same as the old one; 

    }

    // Bubble sort: compare neighbours and swap them if they are in the wrong order.
    // After each pass the biggest unsorted number has "bubbled" to the end.
    static void bubbleSort(int[] a) {
        for (int pass = 1; pass < a.length; pass++) {
            boolean swapped = false;
            for (int j = 0; j < a.length - pass; j++) {
                // TODO 2: if a[j] is bigger than its right neighbour a[j + 1],
                //         swap them (use your swap method) and set swapped = true.
                if(a[j] > a[j + 1]){
                    swap(a, j, j + 1); 
                    swapped = true; 
                } 
            }
            System.out.println("Pass " + pass + ": " + Arrays.toString(a));
            if (!swapped) {
                System.out.println("No swaps in this pass, so the array is sorted. Stop.");
                return;
            }
        }
    }

    // Selection sort: find the smallest unsorted number and swap it into place.
    static void selectionSort(int[] a) {
        for (int i = 0; i < a.length - 1; i++) {
            int minIndex = i;                    // mark the first unsorted number
            for (int j = i + 1; j < a.length; j++) {
                // TODO 3: if a[j] is smaller than the smallest so far (a[minIndex]),
                //         remember its index in minIndex.
                // int[] data = {15, 3, 11, 19, 4, 7};
                if(a[j] < a[minIndex]){
                    minIndex = j;
                }
            }
            swap(a, i, minIndex);
            System.out.println("i = " + i + ", min = " + a[i] + ": " + Arrays.toString(a));
        }
    }

    // Insertion sort: take the next number (the key) and insert it into
    // the sorted part on its left, shifting bigger numbers one place right.
    static void insertionSort(int[] a) {
        for (int i = 1; i < a.length; i++) {
            int key = a[i];
            int j = i - 1;
            // TODO 4: while j >= 0 AND a[j] is bigger than key:
            //           shift a[j] one place right  (a[j + 1] = a[j];)
            //           move j one place left       (j--;)
            while(j >= 0 && a[j] > key){
                a[j + 1] = a[j];
                j--;
            }

            a[j + 1] = key;
            System.out.println("i = " + i + ", key = " + key + ": " + Arrays.toString(a));
        }
    }

    // Merge sort: split the array in half, sort each half, then merge the halves.
    static void mergeSort(int[] a, int left, int right) {
        if (left >= right) {
            return;                              // 0 or 1 number: already sorted
        }
        int mid = (left + right) / 2;
        mergeSort(a, left, mid);                 // sort the left half
        mergeSort(a, mid + 1, right);            // sort the right half
        merge(a, left, mid, right);              // merge the two sorted halves
    }

    // Merge the sorted halves a[left..mid] and a[mid+1..right].
    static void merge(int[] a, int left, int mid, int right) {
        String leftHalf = Arrays.toString(Arrays.copyOfRange(a, left, mid + 1));
        String rightHalf = Arrays.toString(Arrays.copyOfRange(a, mid + 1, right + 1));

        int[] temp = new int[right - left + 1];
        int i = left;        // next number in the left half
        int j = mid + 1;     // next number in the right half

        for (int k = 0; k < temp.length; k++) {
            if (i > mid) {                       // left half is used up: take from the right
                temp[k] = a[j];
                j++;
            } else if (j > right) {              // right half is used up: take from the left
                temp[k] = a[i];
                i++;
            } else {
                // Both halves still have numbers.
                // TODO 5: take the SMALLER of a[i] and a[j]:
                //           if a[i] <= a[j]: temp[k] = a[i]; then i++;
                //           otherwise:       temp[k] = a[j]; then j++;
                if (a[i] <= a[j]){
                    temp[k] = a[i];
                    i++;
                } else {
                    temp[k] = a[j];
                    j++;
                }

            }
        }

        for (int k = 0; k < temp.length; k++) {  // copy temp back into a
            a[left + k] = temp[k];
        }
        System.out.println("merge " + leftHalf + " + " + rightHalf + " -> " + Arrays.toString(temp));
    }

    // Make a copy of the array. (Remember Lecture 2: b = a does NOT copy,
    // it makes b point at the same array.)
    static int[] copy(int[] a) {
        int[] b = new int[a.length];
        for (int i = 0; i < a.length; i++) {
            b[i] = a[i];
        }
        return b;
    }
}
