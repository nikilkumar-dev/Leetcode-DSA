class Solution {
    public int missingNumber(int[] nums) {
        int n = nums.length;
        int sum = (n * (n + 1)) / 2;
        int arr_sum = 0;
        for (int x : nums) {
            arr_sum += x;
        }

        return sum - arr_sum;
    }
}