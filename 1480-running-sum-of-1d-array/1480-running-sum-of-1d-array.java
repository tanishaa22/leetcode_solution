class Solution {
    public int[] runningSum(int[] nums) {
        int[] s = new int[nums.length];
        int sum = nums[0];
        s[0] = sum;

        for (int i = 1; i < nums.length; i++) {
            sum = sum + nums[i];
            s[i] = sum;
        }

        return s;
    }
}