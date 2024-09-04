package SelectionSortingClass;
import java.io.*;
import java.util.*;


/*

Algorithm

1. Import the files intro 3 separate data sets
2. Read the data sets and add them into the arrays
3. Begin sorting the data sets separately, meanwhile, an execution counter tracks the amount of statements executed while the sorting method does its work.
4. Static statements are left to only 1 executions while looping statements are tracked corresponding to the amount of data that is sorted within the data sets.
5. After sorting and tracking the executions, return the counted executions.
6. Display the counted executions separately for each of the data sets.

 */

public class SelectionSort {

    public static void main(String[] args) throws FileNotFoundException {

        // Stores each data set separately
        List<String> dataList1 = new ArrayList<>();
        List<String> dataList2 = new ArrayList<>();
        List<String> dataList3 = new ArrayList<>();

        // Data set file names
        String[] fileNames = {"10KDataSetAscending.txt", "10KDataSetDescending.txt", "10KDataSetRandomized.txt"};

        // Reads each data files and adds the data to the data sets
        List<String>[] dataSets = new List[]{dataList1, dataList2, dataList3};

        for (int i = 0; i < fileNames.length; i++) {
            String fileName = fileNames[i];
            List<String> currentDataSet = dataSets[i];
            try (Scanner kbd = new Scanner(new File(fileName))) {
                while (kbd.hasNextLine()) {
                    currentDataSet.add(kbd.nextLine().trim());
                }
            } catch (FileNotFoundException e) {
                System.out.println("File not found: " + fileName);
            }
        }

        // Sorts the data in the background and displays the counted executions
        Sorting net = new Sorting();

        System.out.print("counted executions in ascending data list: ");
        String[] arr1 = dataList1.toArray(new String[0]);
        int countAsc = net.sort(arr1);
        System.out.println(countAsc + " executions counted\n");

        System.out.print("counted executions in descending data list: ");
        String[] arr2 = dataList2.toArray(new String[0]);
        int countDes = net.sort(arr2);
        System.out.println(countDes + " executions counted\n");

        System.out.print("counted executions in randomized data list: ");
        String[] arr3 = dataList3.toArray(new String[0]);
        int countRand = net.sort(arr3);
        System.out.println(countRand + " executions counted\n");

    }

    // Class for selection sorting
    static class Sorting {


        // SelectionSorting method and execution counter
        int sort(String[] arr) {
            int operationCount = 0;
            operationCount++;
            int n = arr.length;
            operationCount++;

            for (int i = 0; i < n - 1; i++) {
                operationCount++; // counts the for loop
                int min_idx = i;
                operationCount++; // counts the variable

                operationCount++; // counts the for loop
                for (int j = i + 1; j < n; j++) {
                    operationCount++; // counts the if statement
                    if (arr[j].compareTo(arr[min_idx]) < 0) {
                        min_idx = j;
                        operationCount++; // counts the assignment statement
                    }
                }
                operationCount++;

                // The operationCount++ counts each of the code lines below
                operationCount++;
                if (min_idx != i) {
                    String temp = arr[min_idx];
                    operationCount++;
                    arr[min_idx] = arr[i];
                    operationCount++;
                    arr[i] = temp;
                    operationCount++;
                }
            }
            operationCount++;
            return operationCount;
        }
    }
}


