import java.util.ArrayList;
import java.util.List;

// Model class representing a bank transaction
class Transaction {
    String id;
    double fee;
    String timestamp;

    public Transaction(String id, double fee, String timestamp) {
        this.id = id;
        this.fee = fee;
        this.timestamp = timestamp;
    }

    @Override
    public String toString() {
        return id + ":" + fee + "@" + timestamp;
    }
}

public class ques1 {

    public static void main(String[] args) {
        System.out.println("=== Problem 1: Transaction Fee Sorting ===");

        // 1. Initialize input transactions
        List<Transaction> transactions = new ArrayList<>();
        transactions.add(new Transaction("id1", 10.5, "10:00"));
        transactions.add(new Transaction("id2", 25.0, "09:30"));
        transactions.add(new Transaction("id3", 5.0, "10:15"));
        transactions.add(new Transaction("id4", 55.0, "11:00")); // Added an outlier for testing

        // Create separate lists to demonstrate both sorts without overwriting
        List<Transaction> bubbleList = new ArrayList<>(transactions);
        List<Transaction> insertionList = new ArrayList<>(transactions);

        // 2. Perform Bubble Sort (By Fee Ascending)
        bubbleSortByFee(bubbleList);
        System.out.println("BubbleSort (fees): " + bubbleList);

        // 3. Perform Insertion Sort (By Fee Ascending, then Timestamp)
        insertionSortByFeeAndTimestamp(insertionList);
        System.out.println("InsertionSort (fee+ts): " + insertionList);

        // 4. Flag high-fee outliers (> $50)
        findOutliers(transactions, 50.0);
    }

    // --- BUBBLE SORT IMPLEMENTATION ---
    public static void bubbleSortByFee(List<Transaction> list) {
        int n = list.size();
        int passes = 0;
        int swaps = 0;
        boolean swapped;

        for (int i = 0; i < n - 1; i++) {
            swapped = false;
            passes++;
            for (int j = 0; j < n - i - 1; j++) {
                // Compare adjacent elements
                if (list.get(j).fee > list.get(j + 1).fee) {
                    // Swap them
                    Transaction temp = list.get(j);
                    list.set(j, list.get(j + 1));
                    list.set(j + 1, temp);
                    swapped = true;
                    swaps++;
                }
            }
            // Early termination if no elements were swapped in the inner loop (already sorted)
            if (!swapped) break;
        }
        System.out.println("\n[Metrics] Bubble Sort finished in " + passes + " passes with " + swaps + " swaps.");
    }

    // --- INSERTION SORT IMPLEMENTATION ---
    public static void insertionSortByFeeAndTimestamp(List<Transaction> list) {
        int n = list.size();
        for (int i = 1; i < n; i++) {
            Transaction key = list.get(i);
            int j = i - 1;

            // Shift larger elements to the right
            // First sorts by fee. If fees are equal, sorts by timestamp.
            while (j >= 0 && compareTransactions(list.get(j), key) > 0) {
                list.set(j + 1, list.get(j));
                j--;
            }
            list.set(j + 1, key);
        }
    }

    // Helper method to compare by Fee, then by Timestamp (Stable Sort Logic)
    private static int compareTransactions(Transaction t1, Transaction t2) {
        if (t1.fee != t2.fee) {
            return Double.compare(t1.fee, t2.fee);
        }
        return t1.timestamp.compareTo(t2.timestamp);
    }

    // --- OUTLIER DETECTION ---
    public static void findOutliers(List<Transaction> list, double threshold) {
        System.out.print("High-fee outliers (>" + threshold + "): ");
        boolean found = false;
        for (Transaction t : list) {
            if (t.fee > threshold) {
                System.out.print(t.id + " ");
                found = true;
            }
        }
        if (!found) {
            System.out.print("none");
        }
        System.out.println();
    }
}