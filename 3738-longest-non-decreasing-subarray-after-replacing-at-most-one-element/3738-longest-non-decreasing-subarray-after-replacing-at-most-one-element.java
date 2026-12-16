
class Solution {
    public int longestSubarray(int[] nums) {
        int n = nums.length;

        int[] left = new int[n];
        int[] right = new int[n];

        Arrays.fill(left, 1);
        Arrays.fill(right, 1);

        int ans = 1;

        // Step 1: Longest non-decreasing subarray
        // ending at each index
        for (int i = 1; i < n; i++) {
            if (nums[i] >= nums[i - 1]) {
                left[i] = left[i - 1] + 1;
            }

            ans = Math.max(ans, left[i]);
        }

        // Step 2: Longest non-decreasing subarray
        // starting at each index
        for (int i = n - 2; i >= 0; i--) {
            if (nums[i] <= nums[i + 1]) {
                right[i] = right[i + 1] + 1;
            }
        }

        // Step 3: Try replacing each element
        for (int i = 0; i < n; i++) {

            int l = (i > 0) ? left[i - 1] : 0;
            int r = (i < n - 1) ? right[i + 1] : 0;

            // Can connect both sides
            if (i == 0 || i == n - 1 ||
                nums[i - 1] <= nums[i + 1]) {

                ans = Math.max(ans, l + r + 1);

            } else {
                // Can extend only one side
                ans = Math.max(ans, Math.max(l, r) + 1);
            }
        }

        return ans;
    }
}