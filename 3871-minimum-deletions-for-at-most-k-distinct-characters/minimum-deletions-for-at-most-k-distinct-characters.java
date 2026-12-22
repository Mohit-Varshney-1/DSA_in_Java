
import java.util.Arrays;

class Solution {
    public int minDeletion(String s, int k) {

        int freq[] = new int[26];

        // Step 1: Count frequency
        for(int i = 0; i < s.length(); i++) {
            freq[s.charAt(i) - 'a']++;
        }

        // Step 2: Store only non-zero frequencies
        int count = 0;
        int arr[] = new int[26];

        for(int i = 0; i < 26; i++) {
            if(freq[i] > 0) {
                arr[count++] = freq[i];
            }
        }

        // Step 3: Already at most k distinct
        if(count <= k) {
            return 0;
        }

        // Step 4: Sort frequencies
        Arrays.sort(arr, 0, count);

        // Step 5: Delete smallest frequencies
        int ans = 0;

        for(int i = 0; i < count - k; i++) {
            ans += arr[i];
        }

        return ans;
    }
}
