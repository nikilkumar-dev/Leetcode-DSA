class Solution {
    public int[] rearrangeArray(int[] nums) {
        int ans[] = new int[nums.length];

        int idx = 0;
        int odd = 1;
        for (int i = 0; i < nums.length; i++) {
            if (nums[i] > 0 && idx < nums.length) {
                ans[idx] = nums[i];
                idx = idx + 2;
            } else {
                ans[odd] = nums[i];
                odd = odd + 2;
            }

        }

        return ans;
    }
}