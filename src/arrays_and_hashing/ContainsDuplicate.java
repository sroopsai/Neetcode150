package arrays_and_hashing;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.HashSet;
import java.util.Set;

public class ContainsDuplicate {

    public static void main(String[] args) throws IOException {
        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
        System.out.print("Enter nums (e.g. [1, 2, 3, 3] or 1 2 3 3): ");
        int[] nums = parseIntArray(reader.readLine());

        ContainsDuplicate solver = new ContainsDuplicate();
        System.out.println(solver.containsDuplicate(nums));
    }

    private static int[] parseIntArray(String line) {
        if (line == null) {
            return new int[0];
        }
        String cleaned = line.replaceAll("[\\[\\]]", " ").trim();
        if (cleaned.isEmpty()) {
            return new int[0];
        }
        String[] parts = cleaned.split("[,\\s]+");
        int[] nums = new int[parts.length];
        for (int i = 0; i < parts.length; i++) {
            nums[i] = Integer.parseInt(parts[i]);
        }
        return nums;
    }

    /**
     * Determines whether any value appears more than once in {@code nums}.
     *
     * @param nums input integer array
     * @return {@code true} if a duplicate exists, {@code false} otherwise
     */
    public boolean containsDuplicate(int[] nums) {
        // TODO: Implement solution

        Set<Integer> seen = new HashSet<>();
        for (int i : nums) {
            if (!seen.add(i)) return true;
        }
        return false;
        // return Arrays.stream(nums).distinct().count() < nums.length;
        // throw new UnsupportedOperationException("Not implemented yet");
    }
}
