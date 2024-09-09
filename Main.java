/** Algorithm:
1.	Initialize an array of file names and corresponding labels.
2.	Read data from each file and store it in separate data structures 
3.	Create instances of the Selection Sort and Bubble Sort algorithms.
4.	Iterate through the data structures and apply the Selection Sort and Bubble Sort algorithms to each data set.
5.	Count the number of operations performed during each sorting process.
6.	Print the operation counts for each data set and sorting algorithm.**/

//main class
import java.io.*;
import java.util.*;

public class Main {
    public static void main(String[] args) throws FileNotFoundException {

        // Data set file names
        String[] fileNames = {
                "DataSets/10KDataSet/10KDataSetAscending.txt",
                "DataSets/10KDataSet/10KDataSetDescending.txt",
                "DataSets/10KDataSet/10KDataSetRandomized.txt",
                "DataSets/50KDataSet/50KDataSetAscending.txt",
                "DataSets/50KDataSet/50KDataSetDescending.txt",
                "DataSets/50KDataSet/50KDataSetRandomized.txt",
                "DataSets/200KDataSet/200KDataSetAscending.txt",
                "DataSets/200KDataSet/200KDataSetDescending.txt",
                "DataSets/200KDataSet/200KDataSetRandomized.txt",
                "DataSets/500KDataSet/500KDataSetAscending.txt",
                "DataSets/500KDataSet/500KDataSetDescending.txt",
                "DataSets/500KDataSet/500KDataSetRandomized.txt",
                "DataSets/1MDataSet/1MDataSetAscending.txt",
                "DataSets/1MDataSet/1MDataSetDescending.txt",
                "DataSets/1MDataSet/1MDataSetRandomized.txt"
        };

        // Reads each data file and adds the data to the data sets
        List<List<String>> dataSets = new ArrayList<>();

        String[] labels = {
                "10K Data Ascending",
                "10K Data Descending",
                "10K Data Randomized",
                "50K Data Ascending",
                "50K Data Descending",
                "50K Data Randomized",
                "200K Data Ascending",
                "200K Data Descending",
                "200K Data Randomized",
                "500K Data Ascending",
                "500K Data Descending",
                "500K Data Randomized",
                "1M Data Ascending",
                "1M Data Descending",
                "1M Data Randomized"
        };

        for (String fileName : fileNames) {
            List<String> currentDataSet = new ArrayList<>();
            try (Scanner scanner = new Scanner(new File(fileName))) {
                while (scanner.hasNextLine()) {
                    currentDataSet.add(scanner.nextLine().trim());
                }
                dataSets.add(currentDataSet);
            } catch (FileNotFoundException e) {
                System.out.println("File not found: " + fileName);
                dataSets.add(new ArrayList<>());
            }
        }

        Sorting selectionSorter = new Sorting();
        System.out.println("Selection Sort:");

        for (int i = 0; i < fileNames.length; i++) {
            if (dataSets.get(i).isEmpty()) {
                System.out.println(labels[i] + ": Data not available");
                continue;
            }
            String[] arr = dataSets.get(i).toArray(new String[0]);
            long count = selectionSorter.sel(arr);
            System.out.println(labels[i] + ": " + count + " operations");
        }

        System.out.println("\nBubble Sort:");

        for (int i = 0; i < fileNames.length; i++) {
            if (dataSets.get(i).isEmpty()) {
                System.out.println(labels[i] + ": Data not available");
                continue;
            }
            List<String> dataList = dataSets.get(i);
            long count = bubbleSort(dataList);
            System.out.println(labels[i] + ": " + count + " operations");
        }

        System.out.println("\nInsertion Sort:");

        for (int i = 0; i < fileNames.length; i++) {
            if (dataSets.get(i).isEmpty()) {
                System.out.println(labels[i] + ": Data not available");
                continue;
            }
            List<String> dataList = dataSets.get(i);
            long count = insertionSort(dataList);
            System.out.println(labels[i] + ": " + count + " operations");
        }
    }

/**
Bubble Sort Algorithm
1. Initialize n as the list size
2. Initialize operationCount as the number of statements that will be executed
3.Increment the operationCount for the two initializations
4. For the outer loop, compare i with the list size - 1 to start the Sorting
5. Increment operationCount for every comparison, and increment
6. For the inner loop, compare j with n - i - 1 for swapping
7. Increment operationCount for every comparison, increment, and subtraction
8. Compare previous with the next element
9. Update the elements if it meets the condition
10. Increment operationCount for the setting,getting, comparing, and assigning
11. Increment the other initializations (inner and outer loop)
12. Increment again for the comparisons since when it does not meet the condition, it still is counted as an execution of statement
13. return the operationCount
*/
 private static long bubbleSort(List<String> list) {
        int n = list.size();
        long operationCount = 0;
        operationCount += 2; // counts initializations

        for (int i = 0; i < n - 1; i++) {
            operationCount++; // counts increment of i
            operationCount++; // counts i < n
            for (int j = 0; j < n - i - 1; j++) {
                operationCount++; // counts increment of j
                operationCount++; // counts j < n
                operationCount += 2; // counts n - i - 1

                operationCount++; // counts the list.get(j) operation
                operationCount++; // counts the list.get(j + 1) operation
                operationCount++; // counts the compareTo operation
                operationCount++; // counts the > 0 operation
                if (list.get(j).compareTo(list.get(j + 1)) > 0) {
                    String temp = list.get(j);
                    operationCount++; // counts temp assignment
                    list.set(j, list.get(j + 1));
                    operationCount++; // counts index calculation for j + 1
                    operationCount++; // counts list.get(j + 1) operation
                    operationCount++; // counts list.set(j, value) operation
                    list.set(j + 1, temp);
                    operationCount++; // counts index calculation for j + 1
                    operationCount++; // counts list.set(j + 1, temp) operation
                }
            }
        }
        operationCount++; // counts initialization of i in outer loop
        operationCount++; // counts another comparison in the outer loop
        operationCount++; // counts n - 1 in outer loop
        operationCount++; // counts initialization of j in inner loop
        operationCount++; // counts another comparison in the inner loop
        operationCount++; // counts return statement
        return operationCount;
    }
//selection sort
    static class Sorting {

        // SelectionSort method and execution counter
        long sel(String[] arr) {
            long operationCount = 0;
             operationCount++; // counts the initialized variable
            int n = arr.length;
             operationCount++; // counts the initialized variable
        

            for (int i = 0; i < n - 1; i++) {
                operationCount++; // counts the for loop
                int min_idx = i;
                operationCount++; // counts the variable

                for (int j = i + 1; j < n; j++) {
                    operationCount++; // counts the for loop
                    operationCount++; // counts the if statement
                    if (arr[j].compareTo(arr[min_idx]) < 0) {
                        min_idx = j;
                        operationCount++; // counts the assignment statement
                    }
                }
                 operationCount++; // coounts the event of a failed sort in the inner loop

                // The operationCount++ counts each of the code lines below
                if (min_idx != i) {
                    String temp = arr[min_idx];
                    operationCount++;
                    arr[min_idx] = arr[i];
                    operationCount++;
                    arr[i] = temp;
                    operationCount++;
                }
            }
             operationCount++; // Counts the event of a failed sort in the outer loop

            return operationCount;
        }
    }

/**
 *insertionSort Algorithm:
 * 1. Initialize n as the size of the total number of elements.
 * 2. Initialize ctr as 1 for the initialization of n.
 * 3. Increment ctr for counting the process of initialization.
 * 4. Create a for loop for comparing i and n.
 * 5. For each line, ctr increases depending on how many processes it does.
 * 6. Initialize variables needed for the for loop
 * 7. Use while loop for comparison of the elements in the list.
 * 8. While the condition is met, shift list[j] one position to the right.
 * 9. Increment ctr for counting of process
 * 10. Insert the key to the position where it's supposed to be placed.
 * 11. Increment ctr again for counting of process
 * 12. Return the value of ctr to show the number of processes.
 * */
    

    //insertion sort
private static long insertionSort(List<String> list) {
        int n = list.size();
        long ctr = 1; // n initialization

        ctr++; // initialization of int i = 1
        for (int i = 1; i < n; i++) {
            ctr++; // i < n comparison

            String key = list.get(i);
            int j = i - 1;
            ctr += 3; // initialization of key & j; and i - 1

            ctr+= 3; // two comparisons + AND operation of while statement
            while (j >= 0 && list.get(j).compareTo(key) > 0) {
                list.set(j + 1, list.get(j));
                j--;
                ctr += 4; // list.set and list.get operations, j + 1, and j decrement
                ctr += 3; // while (j >= 0 && list.get(j).compareTo(key) > 0) is true
            }

            list.set(j + 1, key);
            ctr += 2; // for list.set operation and j + 1

            // i increments
            ctr++;
        }
        ctr++; // i < n is false

        return ++ctr;
    }
}    

