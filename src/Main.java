/** Algorithm:
1.	Initialize an array of file names and corresponding labels.
2.	Read data from each file and store it in separate data structures 
3.	Create instances of the Selection Sort and Bubble Sort algorithms.
4.	Iterate through the data structures and apply the Selection Sort and Bubble Sort algorithms to each data set.
5.	Count the number of operations performed during each sorting process.
6.	Print the operation counts for each data set and sorting algorithm.
 **/

import java.io.*;
import java.util.*;
import java.util.Scanner;

public class Main {
    CustomerData myList = new CustomerData();
    ObjectCreator obj = new ObjectCreator();
    Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        Main program = new Main();
        try{
            program.run();
        } catch (Exception e) {
            e.printStackTrace();
        }
        System.exit(0);
    }

    private void run() throws IOException {
        chooseDataSet();
        long statementcounter = 0;

        System.out.println("""
                (1.) Bubble Sort
                (2.) Selection Sort
                (3.) Insertion Sort""");
        int choice = Integer.parseInt(sc.nextLine());
        switch (choice) {
            case 1 -> statementcounter = bubbleSort();
            case 2 -> statementcounter = SelectionSort();
            case 3 -> statementcounter = InsertionSort();
        }
        System.out.println(statementcounter);
    }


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
        return count;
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

     private long bubbleSort() {
        myList = obj.customerData;
        List<CustomerData> list = myList.getList();
        long n = list.size();
        long operationCount = 0;

        operationCount += 4; // counts initializations and assignments

        for (int i = 0; i < n - 1; i++) {
            operationCount++; // counts increment of i
            operationCount++; // counts i < n

            for (int j = 0; j < n - i - 1; j++) {
                operationCount++; // counts increment of j
                operationCount++; // counts j < n
                operationCount += 2; // counts n - i - 1 comparisons

                // Compare and possibly swap
                operationCount++; // counts list.get(j) operation
                operationCount++; // counts list.get(j + 1) operation
                operationCount++; // counts compareToIgnoreCase operation
                operationCount++; // counts > 0 operation

                if (list.get(j).getName().compareToIgnoreCase(list.get(j + 1).getName()) > 0) {
                    // Swap elements
                    CustomerData temp = list.get(j);
                    operationCount++; // counts temp assignment
                    list.set(j, list.get(j + 1));
                    operationCount++; // counts list.set(j, value) operation
                    list.set(j + 1, temp);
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
    /**
     * EXPLANATION OF THE myList = obj.customerData
     * In-order to access the data from the customerData inside the object creator class
     * customerData is where our data set are stored
     * We are just assigning object to new variable
     *
     * @return
     */

   /**
     * Selection Sort Algorithm
     * 1. Initialize n as the size of the array.
     * 2. Initialize operationCount to count the number of executed statements.
     * 3. Increment operationCount for the initializations of n and operationCount.
     * 4. Start the outer loop where i ranges from 0 to n - 2:
     *    a. Increment operationCount for each iteration of the outer loop.
     *    b. Initialize min_idx to i.
     *    c. Increment operationCount for the initialization of min_idx.
     * 5. Start the inner loop where j ranges from i + 1 to n - 1:
     *    a. Increment operationCount for each iteration of the inner loop.
     *    b. Compare arr[j] with arr[min_idx] using the compareTo method.
     *       - Increment operationCount for the comparison operation.
     *       - If arr[j] is less than arr[min_idx], update min_idx to j.
     *         - Increment operationCount for the assignment operation.
     * 6. After the inner loop ends, check if min_idx is different from i:
     *    a. Increment operationCount for this condition check.
     *    b. If true, swap the elements at indices min_idx and i:
     *       - Increment operationCount for the assignment operations of swapping elements.
     * 7. Increment operationCount for each iteration of the outer loop where no swap happens.
     * 8. After both loops finish, return the operationCount.
     */
    private long SelectionSort() {
    // Ensure `obj` and `myList` are properly initialized before calling this method
    List<CustomerData> list = obj.customerData.getList(); // Assuming `obj` is an instance of a class with a `customerData` property
    long n = list.size();
    long operationCount = 0;

    operationCount += 3; // for initializing `list`, `n`, and `operationCount`

    for (int i = 0; i < n - 1; i++) {
        int min_idx = i;
        operationCount += 2; // for `min_idx` initialization and outer loop condition check

        for (int j = i + 1; j < n; j++) {
            operationCount += 2; // for `j` initialization and inner loop condition check

            if (list.get(j).getName().compareToIgnoreCase(list.get(min_idx).getName()) < 0) {
                min_idx = j;
                operationCount++; // for assignment of `min_idx`
            }

            operationCount += 3; // for list access (`list.get(j)`, `list.get(min_idx)`) and `compareToIgnoreCase` call
        }

        if (min_idx != i) {
            CustomerData temp = list.get(min_idx);
            list.set(min_idx, list.get(i));
            list.set(i, temp);
            operationCount += 4; // for assignments and `temp` initialization
        }

        operationCount += 1; // for the `if` statement in the outer loop
    }

    return operationCount;
}

    private void chooseDataSet() throws IOException {
        List <String> dataSets = new ArrayList<>();
        System.out.println("""
                (1.) 10K Data Set Ascending
                (2.) 10K Data Set Descending
                (3.) 10K Data Set Randomized
                (4.) 50K Data Set Ascending
                (5.) 50K Data Set Descending
                (6.) 50K Data Set Randomized
                (7.) 200K Data Set Ascending
                (8.) 200K Data Set Descending
                (9.) 200K Data Set Randomized
                (10.) 500K Data Set Ascending
                (11.) 500K Data Set Descending
                (12.) 500K Data Set Randomized
                (13.) 1M Data Set Ascending
                (14.) 1M Data Set Descending
                (15.) 1M Data Set Randomized
                """);

        System.out.print("Enter the data set you are sorting: ");
        int choice = Integer.parseInt(sc.nextLine());
            switch (choice){
                case 1 -> obj.readCustomerData("DataSets/10KDataSet/10KDataSetAscending.txt");
                case 2 -> obj.readCustomerData("DataSets/10KDataSet/10KDataSetDescending.txt");
                case 3 -> obj.readCustomerData("DataSets/10KDataSet/10KDataSetRandomized.txt");
                case 4 -> obj.readCustomerData("DataSets/50KDataSet/50KDataSetAscending");
                case 5 -> obj.readCustomerData("DataSets/50KDataSet/50KDataSetDescending");
                case 6 -> obj.readCustomerData("DataSets/50KDataSet/50KDataSetRandomized");
                case 7 -> obj.readCustomerData("DataSets/200KDataSet/200KDataSetAscending.txt");
                case 8 -> obj.readCustomerData("DataSets/200KDataSet/200KDataSetDescending.txt");
                case 9 -> obj.readCustomerData("DataSets/200KDataSet/200KDataSetRandomized.txt");
                case 10 -> obj.readCustomerData("DataSets/500KDataSet/500KDataSetAscending.txt");
                case 11 -> obj.readCustomerData("DataSets/500KDataSet/500KDataSetDescending.txt");
                case 12 -> obj.readCustomerData("DataSets/500KDataSet/500KDataSetRandomized.txt");
                case 13 -> obj.readCustomerData("DataSets/1MDataSet/1MDataSetAscending.txt");
                case 14 -> obj.readCustomerData("DataSets/1MDataSet/1MDataSetDescending.txt");
                case 15 -> obj.readCustomerData("DataSets/1MDataSet/1MDataSetRandomized.txt");
            }
    }

}    

