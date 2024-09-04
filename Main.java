//main class

//bubble sort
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
//insertion sort
