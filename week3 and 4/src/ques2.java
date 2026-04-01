import java.util.Arrays;

class Client {
    String id;
    int riskScore;
    double accountBalance;

    public Client(String id, int riskScore, double accountBalance) {
        this.id = id;
        this.riskScore = riskScore;
        this.accountBalance = accountBalance;
    }

    @Override
    public String toString() {
        return id + "(" + riskScore + ")";
    }
}

public class ques2 {

    public static void main(String[] args) {
        System.out.println("=== Problem 2: Client Risk Score Ranking ===");

        Client[] clientsForBubble = {
                new Client("clientC", 80, 5000),
                new Client("clientA", 20, 10000),
                new Client("clientB", 50, 7500)
        };

        Client[] clientsForInsertion = Arrays.copyOf(clientsForBubble, clientsForBubble.length);

        // Bubble Sort (Ascending by Risk Score)
        bubbleSortAsc(clientsForBubble);
        System.out.println("Bubble (asc): " + Arrays.toString(clientsForBubble));

        // Insertion Sort (Descending by Risk Score, then Balance)
        insertionSortDesc(clientsForInsertion);
        System.out.println("Insertion (desc): " + Arrays.toString(clientsForInsertion));

        // Print Top Risks
        System.out.println("Top 3 risks: " + Arrays.toString(Arrays.copyOfRange(clientsForInsertion, 0, Math.min(3, clientsForInsertion.length))));
    }

    public static void bubbleSortAsc(Client[] arr) {
        int n = arr.length;
        int swaps = 0;
        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - i - 1; j++) {
                if (arr[j].riskScore > arr[j + 1].riskScore) {
                    Client temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                    swaps++;
                }
            }
        }
        System.out.println("// Swaps: " + swaps);
    }

    public static void insertionSortDesc(Client[] arr) {
        int n = arr.length;
        for (int i = 1; i < n; i++) {
            Client key = arr[i];
            int j = i - 1;

            while (j >= 0 && compareDesc(arr[j], key) < 0) {
                arr[j + 1] = arr[j];
                j--;
            }
            arr[j + 1] = key;
        }
    }

    private static int compareDesc(Client c1, Client c2) {
        if (c1.riskScore != c2.riskScore) {
            return Integer.compare(c1.riskScore, c2.riskScore); // We will invert this in the while loop
        }
        return Double.compare(c1.accountBalance, c2.accountBalance);
    }
}
