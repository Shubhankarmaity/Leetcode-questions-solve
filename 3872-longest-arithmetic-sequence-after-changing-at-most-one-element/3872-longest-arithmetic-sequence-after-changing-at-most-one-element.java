
class Solution {
    public int longestArithmetic(int[] nums) {
        int n = nums.length;
        int[] l = new int[n];
        int[] r = new int[n];

        l[0] = r[n - 1] = 1;
        l[1] = r[n - 2] = 2;

        for (int i = 2; i < n; i++)
            l[i] = nums[i] - nums[i - 1] ==
                   nums[i - 1] - nums[i - 2] ? l[i - 1] + 1 : 2;

        for (int i = n - 3; i >= 0; i--)
            r[i] = nums[i + 1] - nums[i] ==
                   nums[i + 2] - nums[i + 1] ? r[i + 1] + 1 : 2;

        int ans = Math.max(l[n - 2], r[1]) + 1;

        for (int i = 1; i < n - 1; i++) {
            ans = Math.max(ans, Math.max(l[i - 1], r[i + 1]) + 1);

            int d = nums[i + 1] - nums[i - 1];
            if (d % 2 != 0) continue;
            d /= 2;

            int a = 1, b = 1;

            if (i >= 2 && nums[i - 1] - nums[i - 2] == d)
                a = l[i - 1];

            if (i + 2 < n && nums[i + 2] - nums[i + 1] == d)
                b = r[i + 1];

            ans = Math.max(ans, a + b + 1);
        }

        return ans;
    }
}
