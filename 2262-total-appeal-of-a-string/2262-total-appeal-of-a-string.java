class Solution {
    public long appealSum(String s) {
        int[] last = new int[26];
        long total = 0;
        long current = 0;

        for (int i = 0; i < s.length(); i++) {
            int ch = s.charAt(i) - 'a';

            current += i + 1 - last[ch];
            last[ch] = i + 1;

            total += current;
        }

        return total;
    }
}