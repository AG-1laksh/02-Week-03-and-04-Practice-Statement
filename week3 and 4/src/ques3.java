import java.util.Arrays;

class Trade {
    String id;
    int volume;

    public Trade(String id, int volume) {
        this.id = id;
        this.volume = volume;
    }

    @Override
    public String toString() { return id + ":" + volume; }
}

public class ques3 {

    public static void main(String[] args) {
        System.out.println("=== Problem 3: Historical Trade Volume Analysis ===");

        Trade[] trades1 = {new Trade("trade3", 500), new Trade("trade1", 100), new Trade("trade2", 300)};
        Trade[] trades2 = Arrays.copyOf(trades1, trades1.length);

        // Merge Sort (Ascending)
        mergeSort(trades1, 0, trades1.length - 1);
        System.out.println("MergeSort (asc): " + Arrays.toString(trades1));

        // Quick Sort (Descending)
        quickSort(trades2, 0, trades2.length - 1);
        System.out.println("QuickSort (desc): " + Arrays.toString(trades2));

        // Compute total volume
        int totalVolume = 0;
        for (Trade t : trades1) totalVolume += t.volume;
        System.out.println("Merged total volume: " + totalVolume);
    }

    // --- MERGE SORT (Stable) ---
    public static void mergeSort(Trade[] arr, int left, int right) {
        if (left < right) {
            int mid = left + (right - left) / 2;
            mergeSort(arr, left, mid);
            mergeSort(arr, mid + 1, right);
            merge(arr, left, mid, right);
        }
    }

    private static void merge(Trade[] arr, int left, int mid, int right) {
        Trade[] leftArray = Arrays.copyOfRange(arr, left, mid + 1);
        Trade[] rightArray = Arrays.copyOfRange(arr, mid + 1, right + 1);

        int i = 0, j = 0, k = left;
        while (i < leftArray.length && j < rightArray.length) {
            if (leftArray[i].volume <= rightArray[j].volume) {
                arr[k++] = leftArray[i++];
            } else {
                arr[k++] = rightArray[j++];
            }
        }
        while (i < leftArray.length) arr[k++] = leftArray[i++];
        while (j < rightArray.length) arr[k++] = rightArray[j++];
    }

    // --- QUICK SORT (In-place, Unstable) ---
    public static void quickSort(Trade[] arr, int low, int high) {
        if (low < high) {
            int pi = lomutoPartition(arr, low, high);
            quickSort(arr, low, pi - 1);
            quickSort(arr, pi + 1, high);
        }
    }

    private static int lomutoPartition(Trade[] arr, int low, int high) {
        Trade pivot = arr[high]; // Median/Random can be used here for optimization
        int i = (low - 1);
        for (int j = low; j < high; j++) {
            if (arr[j].volume >= pivot.volume) { // Descending order
                i++;
                Trade temp = arr[i];
                arr[i] = arr[j];
                arr[j] = temp;
            }
        }
        Trade temp = arr[i + 1];
        arr[i + 1] = arr[high];
        arr[high] = temp;
        return i + 1;
    }
}