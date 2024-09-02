package prelim;
import java.util.ArrayList;
import java.util.List;

public class InsertionSort {
    private CostumerData costumerData;
    private static int statementCounter = 0; // statement counter

    private void incrementCounter() {
        statementCounter++;
    }
    public void toSort(){
        incrementCounter();
        List<CostumerData> list = new ArrayList<>();
        incrementCounter();
        list = costumerData.getList();
        incrementCounter();
        int arraySize = list.size();
        incrementCounter();
        for (int i = 0; i < arraySize; i++) {
            incrementCounter();
            CostumerData key = list.get(i);
            incrementCounter();
            int j = i - 1;

            while(true){
                incrementCounter();
                if(j >= 0 && list.get(j).getLastName().compareToIgnoreCase(key.getLastName()) < 0){
                    incrementCounter();
                    list.set(j + 1, list.get(j));
                    incrementCounter();
                    j = j - 1;
                } else {
                    break;
                }
            }
            incrementCounter();
                list.set(j + 1, key);
        }
        incrementCounter();
        System.out.println("Number of statements executed: " + statementCounter);
    }
}

