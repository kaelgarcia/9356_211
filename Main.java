//main class

//selection sort

//bubble sort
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
