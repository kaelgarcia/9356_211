/**
 * This class fucos on creating object and storing them into an array of the reference class
 * Agorithm :
 * 1. Import my BufferedReader class
 * 2. Insantiate the cosutmerData class
 * 3. Instantiate the BufferedReader naming it readCostumerData
 * 4. Create a new list to store the objects
 * 5. Using a loop split each data using using a regex of ","
 * 6. Add the object into the list that you have created
 * 7. Then set the list data of the reference class passing the list that you have created
 */

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class ObjectCreator {
    CustomerData customerData = new CustomerData();
    public void readCustomerData(String filePath) throws IOException {
        BufferedReader fileReader = new BufferedReader(new FileReader(filePath));
        List<CustomerData> customerList = new ArrayList<>();
        String line;

        while ((line = fileReader.readLine()) != null) {
            String[] data = line.split(",");
            if (data.length >= 5) {
                customerList.add(new CustomerData(data[0], data[1], data[2], data[3], data[4]));
            }
        }
        fileReader.close();
        customerData.setList(customerList);
    }
}