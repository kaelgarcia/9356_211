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