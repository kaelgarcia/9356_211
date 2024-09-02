import java.io.*;
import java.util.*;

public class Main {
    private static int operationCount = 0;

    public static void main(String[] args) throws IOException {
        String[] filenames = {"10KDataSet/Tester.txt"};

        ObjectCreator objectCreator = new ObjectCreator();

        for (String filename : filenames) {
            File file = new File(filename);
            List<CustomerData> data = objectCreator.readCustomerData(file.getAbsolutePath());

            if (data != null) {
                operationCount += bubbleSort(data);
            }
        }

        System.out.println("Bubble Sort Executions: " +  operationCount);
    }

    //Bubble Sort
    private static int bubbleSort(List<CustomerData> list) {
        int n = list.size(); // 1 operation
        int bubbleOperationCount = 0; // 1 operation
        bubbleOperationCount += 2; // counts initializations

        for (int i = 0; i < n - 1; i++) { //1 + (n+1) + n
            bubbleOperationCount++; //counts increment of i
            bubbleOperationCount++; //counts i<n-1
            for (int j = 0; j < n - i - 1; j++) { // 1 + (n+1) + n
                bubbleOperationCount++; //counts increment of j
                bubbleOperationCount++; //counts j<n-i-1
                bubbleOperationCount++; //counts if statement
                if (list.get(j).getName().compareTo(list.get(j + 1).getName()) > 0) {
                    CustomerData temp = list.get(j); // 1 operation
                    bubbleOperationCount++; //counts replacement
                    list.set(j, list.get(j + 1)); // 1 operation
                    bubbleOperationCount++; //counts moving
                    list.set(j + 1, temp); // 1 operation
                    bubbleOperationCount++; //counts swapping
                }

            }
        }
        bubbleOperationCount++; //counts initialization of i in outer loop
        bubbleOperationCount++; //counts initialization of j in inner loop
        bubbleOperationCount++; //counts comparative statement in outer loop
        bubbleOperationCount++; //counts comparative statement in inner loop
        bubbleOperationCount++; //counts return statement
        return bubbleOperationCount;
    }

}