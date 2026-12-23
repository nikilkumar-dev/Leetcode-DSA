class Solution {
    public int maxProduct(int[] nums) {
        int max = Integer.MIN_VALUE;
        int maxSoFar = 1;

        for (int i = 0; i < nums.length; i++) {
            maxSoFar *= nums[i];

            if (maxSoFar > max) {
                max = maxSoFar;
            }
            if (maxSoFar == 0) {
                maxSoFar = 1;
            }
        }

        maxSoFar = 1;
        for (int i = nums.length - 1; i >= 0; i--) {
            maxSoFar *= nums[i];

            if (maxSoFar > max) {
                max = maxSoFar;
            }
            if (maxSoFar == 0) {
                maxSoFar = 1;
            }
        }

        return max;
    }
}