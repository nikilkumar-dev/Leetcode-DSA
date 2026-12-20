class Solution {
    public int maximumProduct(int[] nums) {
        int n = nums.length;
        Arrays.sort(nums);
        int max = Integer.MIN_VALUE;

        if (nums[n - 1] * nums[n - 2] * nums[n - 3] > nums[0] * nums[n - 1] * nums[n - 2]) {
            max = nums[n - 1] * nums[n - 2] * nums[n - 3];
        } else {
            max = nums[0] * nums[n - 1] * nums[n - 2];
        }

        if (nums[0] * nums[1] * nums[n - 1] > max) {
            max = nums[0] * nums[1] * nums[n - 1];
        }

        return max;
    }
}