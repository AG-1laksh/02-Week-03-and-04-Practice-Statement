public class ques6 {
    public static void main(String[] args) {
        System.out.println("=== Problem 6: Risk Threshold Binary Lookup ===");
        int[] risks = {10, 25, 50, 100};
        int target = 30;

        // Linear Search for exact match
        int linearComps = 0;
        boolean found = false;
        for (int risk : risks) {
            linearComps++;
            if (risk == target) {
                found = true; break;
            }
        }
        System.out.println("Linear: threshold=" + target + " -> " + (found ? "found" : "not found") + " (" + linearComps + " comps)");

        // Binary Search for Floor and Ceiling
        int low = 0, high = risks.length - 1;
        int floor = -1, ceiling = -1;
        int binaryComps = 0;

        while (low <= high) {
            binaryComps++;
            int mid = low + (high - low) / 2;

            if (risks[mid] == target) {
                floor = risks[mid];
                ceiling = risks[mid];
                break;
            } else if (risks[mid] < target) {
                floor = risks[mid]; // Largest value <= target
                low = mid + 1;
            } else {
                ceiling = risks[mid]; // Smallest value >= target
                high = mid - 1;
            }
        }

        System.out.println("Binary floor(" + target + "): " + floor + ", ceiling: " + ceiling + " (" + binaryComps + " comps)");
    }
}