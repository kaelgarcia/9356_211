import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class ObjectCreator {
    public void CreateObj(File nameFile) throws IOException { // use the pathway instead of the name file
        BufferedReader fileReader  = new BufferedReader(new FileReader());//File pathway;
        List<CostumerData> costumer = new ArrayList<>(); // List to store the object
        CostumerData CD = new CostumerData(); //reference variable
        while(fileReader.readLine() != null){ // check if each line of the text file is occupied
            String [] Data = fileReader.readLine().split(",");
            costumer.add(new CostumerData(Data[0],Data[1],Data[2],Data[3],Data[5]));
        }
        fileReader.close();
        CD.setList(costumer);
    }
}