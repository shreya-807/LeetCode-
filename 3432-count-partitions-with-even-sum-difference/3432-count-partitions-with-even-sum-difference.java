class Solution {
    public int countPartitions(int[] nums) {
        int[] prefix = new int[nums.length];
        prefix[0] = nums[0];
        for (int i = 1; i < nums.length; i++) {
            prefix[i] = prefix[i - 1] + nums[i];
        }
        int[] suffix = new int[nums.length];
        suffix[nums.length - 1] = nums[nums.length - 1];
        for (int i = nums.length - 2; i >= 0; i--) {
            suffix[i] = suffix[i + 1] + nums[i];
        }
        int count = 0;
        for (int i = 0; i < suffix.length - 1; i++) {
            int diff = prefix[i] - suffix[i + 1];
            if (diff % 2 == 0) {
                count++;
            }
        }
        return count;

    }
}