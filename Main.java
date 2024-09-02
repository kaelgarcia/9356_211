import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.List;

//main method is ginawa ko lang para marun
public class Main {
    private static int operationCount = 0;

    public static void main(String[] args) {
        try {
            List<CustomerData> customerList = ObjectCreator.readCustomerData("10KDataSet/Testet.txt");


            if (customerList.isEmpty()) {
                System.out.println("No data was read from the file.");
                return;
            }

            int statementsExecuted = bubbleSort(customerList);
            System.out.println("Number of statements executed: " + statementsExecuted);
        } catch (FileNotFoundException e1) {
            System.out.println("File does not exist.\n" + e1.toString());
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

//bubble sort
    private static int bubbleSort(List<CustomerData> list) {
        int n = list.size(); // 1 operation
        int operationCount = 0; // 1 operation
        operationCount+=2; // counts initializations

        for (int i = 0; i < n - 1; i++) { //1 + (n+1) + n
            operationCount++; //counts increment of i
            operationCount++; //counts i<n-1
            for (int j = 0; j < n - i - 1; j++) { // 1 + (n+1) + n
                operationCount++; //counts increment of j
                operationCount++; //counts j<n-i-1
                if (list.get(j).getName().compareTo(list.get(j + 1).getName()) > 0) {
                    operationCount++; //counts if statement
                    CustomerData temp = list.get(j); // 1 operation
                    operationCount++; //counts replacement
                    list.set(j, list.get(j + 1)); // 1 operation
                    operationCount++; //counts moving
                    list.set(j + 1, temp); // 1 operation
                    operationCount++; //counts swapping
                }

            }
        }
        operationCount++; //counts initialization of i in outer loop
        operationCount++; //counts initialization of j in inner loop
        operationCount++; //counts return statement
        return operationCount;
    }

}
