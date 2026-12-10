
class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
        HashMap<Integer, Integer> map = new HashMap<>();

        // Store value -> index
        for (int i = 0; i < nums.length; i++) {
            map.put(nums[i], i);
        }

        // Perform replacement operations
        for (int[] op : operations) {
            int oldVal = op[0];
            int newVal = op[1];

            int index = map.get(oldVal);

            map.remove(oldVal);
            map.put(newVal, index);

            nums[index] = newVal;
        }

        return nums;
    }
}