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
