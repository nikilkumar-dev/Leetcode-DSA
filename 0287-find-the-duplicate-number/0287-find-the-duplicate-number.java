class Solution {
    public int findDuplicate(int[] nums) {
        int res = 0;

        for (int i = 0; i < nums.length; i++) {
            int num = Math.abs(nums[i]);
            int idx = num - 1;
            
            if (nums[idx] < 0) {
                res=num;
            }else{
                nums[idx] = -nums[idx];
            }
        }
        return res;
    }
}