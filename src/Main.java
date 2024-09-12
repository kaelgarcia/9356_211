/**
 * Algorithm for Main Class:
 *
 * Create an instance of the Main class.
 * Initialize CustomerData and ObjectCreator objects.
 *
 * Call the run method.
 * Catch any exceptions that may occur and print the stack trace.
 *
 * Iterate through the DATA_SETS array.
 * For each data set:
 * Read the customer data using the ObjectCreator object.
 * Perform sort analysis for each sorting algorithm.
 * Print the results for each data set and sorting algorithm.
 * 
 * For each sorting algorithm:
 * Call the corresponding sorting method.
 * Get the statement count for the sorting algorithm.
 * Print the results for the data set and sorting algorithm.
 * 
 * Exit the program.
 */
 
import java.io.*;
import java.util.*;

public class Main {
    CustomerData myList = new CustomerData();
    ObjectCreator obj = new ObjectCreator();
    private static final String[] DATA_SETS = {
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

    private static final String[] DATA_SET_NAMES = {
            "10K Data Set Ascending",
            "10K Data Set Descending",
            "10K Data Set Randomized",
            "50K Data Set Ascending",
            "50K Data Set Descending",
            "50K Data Set Randomized",
            "200K Data Set Ascending",
            "200K Data Set Descending",
            "200K Data Set Randomized",
            "500K Data Set Ascending",
            "500K Data Set Descending",
            "500K Data Set Randomized",
            "1M Data Set Ascending",
            "1M Data Set Descending",
            "1M Data Set Randomized"

    };

    public static void main(String[] args) {
        Main program = new Main();
        try {
            program.run();
        } catch (Exception e) {
            e.printStackTrace();
        }
        System.exit(0);
    }
private void run() throws IOException {
        System.out.println("Bubble Sort:");
        performSortAnalysis("BubbleSort");

        System.out.println("\nSelection Sort:");
        performSortAnalysis("SelectionSort");

        System.out.println("\nInsertion Sort:");
        performSortAnalysis("InsertionSort");
    }

    private void performSortAnalysis(String sortAlgorithm) throws IOException {
        for (int i = 0; i < DATA_SETS.length; i++) {
            obj.readCustomerData(DATA_SETS[i]);
            long statementCount = switch (sortAlgorithm) {
                case "BubbleSort" -> bubbleSort();
                case "SelectionSort" -> SelectionSort();
                case "InsertionSort" -> InsertionSort();
                default -> throw new IllegalArgumentException("Unknown sorting algorithm: " + sortAlgorithm);
            };
            System.out.printf("%s: %d%n", DATA_SET_NAMES[i], statementCount);
        }
    }
     /**
     Bubble Sort Algorithm
     1. set the obj.customerData as myList
     2. get the customer data and declare it as a list
     3. assign the list size to n
     4. Initialize operationCount
     5. Increment the first 4 steps to the operationCount
     6. On the outer loop, it will check if i will exceed the list size - counter would be updated
     7. On the inner loop, it will get the elements & swap them - counter would be updated
     8. The elements are then compared - counter would be updated
     9. Swapping would occur, it would get the 1st element to be assigned to temp - counter would be updated
     10. Next, it would place the 2nd element on index 0 - counter would be updated
     11. Finally, the element on temp would be placed on index 1 - counter would be updated
     12. For final conditions, they are also counted - counter would be updated twice
     13. It will now return the total of statements in the bubble sort. - counter would be updated
     */

    private long bubbleSort() {
        myList = obj.customerData;
        List<CustomerData> list = myList.getList();
        long n = list.size();
        long operationCount = 0;

        operationCount += 4; // counts initializations and assignments

        for (int i = 0; i < n - 1; i++) {
            operationCount++; // counts loop
            for (int j = 0; j < n - i - 1; j++) {
                operationCount++; // counts loop

                if (list.get(j).getName().compareToIgnoreCase(list.get(j + 1).getName()) > 0) {
                    CustomerData temp = list.get(j);
                    list.set(j, list.get(j + 1));
                    list.set(j + 1, temp);
                    operationCount+=3; // counts the swapping of elements
                }
                operationCount++; // counts if statement
            }
            operationCount++; // counts the inner loop for the final time
        }
        operationCount++; // counts the outer loop for the final time
        operationCount++; // counts return statement

        return operationCount;
    }

    /**
     Selection Sort Algorithm
     1. Set the obj.customerData as myList.
     2. Get the customer data and declare it as a list.
     3. Assign the list size to n.
     4. Initialize operationCount.
     5. Increment the first 4 steps to the operationCount.
     6. On the outer loop, it will check if i will exceed n - 1 - counter would be updated.
     7. Assign the current index to min_idx - counter would be updated.
     8. On the inner loop, compare list[j] and list[min_idx] - counter would be updated.
     9. If a smaller element is found, assign its index to min_idx - counter would be updated.
     10. After the inner loop, check if min_idx has changed - counter would be updated.
     11. If min_idx is different, swap elements at index i and min_idx - counter would be updated.
     12. The swap involves assigning the element at min_idx to temp - counter would be updated.
     13. Then, place the element at index i to min_idx - counter would be updated.
     14. Finally, place the temp value at index i - counter would be updated.
     15. For final conditions and loop statements, they are counted - counter would be updated.
     16. It will now return the total of statements in the selection sort - counter would be updated.
     */

    private long SelectionSort() {
    // Ensure obj and myList are properly initialized before calling this method
    List<CustomerData> list = obj.customerData.getList(); // Assuming obj is an instance of a class with a customerData property
    long n = list.size();
    long operationCount = 0;

    operationCount += 3; // for initializing list, n, and operationCount

    for (int i = 0; i < n - 1; i++) {
        int min_idx = i;
        operationCount += 2; // for min_idx initialization and outer loop condition check

        for (int j = i + 1; j < n; j++) {
            operationCount += 2; // for j initialization and inner loop condition check

            if (list.get(j).getName().compareToIgnoreCase(list.get(min_idx).getName()) < 0) {
                min_idx = j;
                operationCount++; // for assignment of min_idx
            }

            operationCount += 3; // for list access (list.get(j), list.get(min_idx)) and compareToIgnoreCase call
        }

        if (min_idx != i) {
            CustomerData temp = list.get(min_idx);
            list.set(min_idx, list.get(i));
            list.set(i, temp);
            operationCount += 4; // for assignments and temp initialization
        }

        operationCount += 1; // for the if statement in the outer loop
    }
    operationCount++; // for return statement

    return operationCount;
}
/**
     *Insertion Sort Algorithm:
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
     * 
     */



private long InsertionSort() {
        myList = obj.customerData;
        List<CustomerData> list = myList.getList();
        CustomerData key;
        long count = 0;
        count += 2; //for the "list variable" & count

        for(int i = 0; i < list.size(); i++) {
            key = list.get(i);
            int j = i - 1;

            count += 3; // the for loop, key and integer j
            while(j >= 0 && list.get(j).getName().compareToIgnoreCase(key.getName()) > 0) {
                list.set(j + 1, list.get(j));
                j = j - 1;
                count += 2; //for the two statements above
            }
            list.set(j + 1, key);
            count += 2; //for the while loop and set
        }
        count++; // for return statement
        return count;
    }

}

