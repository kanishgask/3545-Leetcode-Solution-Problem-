
import java.util.*;

class Solution {
    public int minDeletion(String s, int k) {
        int[] freq = new int[26];

        // Count character frequencies
        for (char ch : s.toCharArray()) {
            freq[ch - 'a']++;
        }

        // Store only non-zero frequencies
        int[] arr = new int[26];
        int n = 0;

        for (int f : freq) {
            if (f > 0) {
                arr[n++] = f;
            }
        }

        // If distinct characters <= k
        if (n <= k) {
            return 0;
        }

        // Sort frequencies
        Arrays.sort(arr, 0, n);

        int deletions = 0;
        int remove = n - k;

        // Delete characters with smallest frequencies
        for (int i = 0; i < remove; i++) {
            deletions += arr[i];
        }

        return deletions;
    }
}
