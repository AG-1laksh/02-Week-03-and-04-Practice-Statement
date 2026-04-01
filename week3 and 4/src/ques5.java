import java.util.Arrays;

public class ques5 {
    public static void main(String[] args) {
        System.out.println("=== Problem 5: Account ID Lookup ===");
        String[] logs = {"accB", "accA", "accB", "accC"};
        String target = "accB";

        // Linear Search
        int linearComps = 0;
        int firstIndex = -1;
        for (int i = 0; i < logs.length; i++) {
            linearComps++;
            if (logs[i].equals(target)) {
                firstIndex = i;
                break; // Found first occurrence
            }
        }
        System.out.println("Linear first " + target + ": index " + firstIndex + " (" + linearComps + " comparisons)");

        // Binary Search requires sorted array
        Arrays.sort(logs); // -> [accA, accB, accB, accC]
        int binaryComps = 0;
        int low = 0, high = logs.length - 1;
        int foundIndex = -1;

        while (low <= high) {
            binaryComps++;
            int mid = low + (high - low) / 2;
            int cmp = logs[mid].compareTo(target);

            if (cmp == 0) {
                foundIndex = mid;
                break; // Found one exact match
            } else if (cmp < 0) {
                low = mid + 1;
            } else {
                high = mid - 1;
            }
        }

        // Count duplicates around the found index
        int count = 0;
        if (foundIndex != -1) {
            count = 1;
            int left = foundIndex - 1;
            while (left >= 0 && logs[left].equals(target)) { count++; left--; binaryComps++; }
            int right = foundIndex + 1;
            while (right < logs.length && logs[right].equals(target)) { count++; right++; binaryComps++; }
        }

        System.out.println("Binary " + target + ": index " + foundIndex + " (" + binaryComps + " comparisons), count=" + count);
    }
}