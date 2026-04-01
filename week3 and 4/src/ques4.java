import java.util.Arrays;

class Asset {
    String ticker;
    double returnRate;
    double volatility;

    public Asset(String ticker, double returnRate, double volatility) {
        this.ticker = ticker;
        this.returnRate = returnRate;
        this.volatility = volatility;
    }

    @Override
    public String toString() { return ticker + ":" + (int)(returnRate) + "%"; }
}

public class ques4 {
    public static void main(String[] args) {
        System.out.println("=== Problem 4: Portfolio Return Sorting ===");

        Asset[] assetsForMerge = {
                new Asset("AAPL", 12, 1.2),
                new Asset("TSLA", 8, 2.5),
                new Asset("GOOG", 15, 1.1)
        };
        Asset[] assetsForQuick = Arrays.copyOf(assetsForMerge, assetsForMerge.length);

        // Built-in Arrays.sort uses a stable Merge Sort variant (TimSort) for objects
        Arrays.sort(assetsForMerge, (a, b) -> Double.compare(a.returnRate, b.returnRate));
        System.out.println("MergeSort (asc): " + Arrays.toString(assetsForMerge));

        // Quick Sort (Desc Return + Asc Volatility)
        quickSortAssets(assetsForQuick, 0, assetsForQuick.length - 1);
        System.out.println("QuickSort (desc): " + Arrays.toString(assetsForQuick));
    }

    public static void quickSortAssets(Asset[] arr, int low, int high) {
        if (low < high) {
            int pi = partition(arr, low, high);
            quickSortAssets(arr, low, pi - 1);
            quickSortAssets(arr, pi + 1, high);
        }
    }

    private static int partition(Asset[] arr, int low, int high) {
        Asset pivot = arr[high];
        int i = low - 1;
        for (int j = low; j < high; j++) {
            // Sort by return DESC, then volatility ASC
            boolean condition = (arr[j].returnRate > pivot.returnRate) ||
                    (arr[j].returnRate == pivot.returnRate && arr[j].volatility < pivot.volatility);
            if (condition) {
                i++;
                Asset temp = arr[i]; arr[i] = arr[j]; arr[j] = temp;
            }
        }
        Asset temp = arr[i + 1]; arr[i + 1] = arr[high]; arr[high] = temp;
        return i + 1;
    }
}