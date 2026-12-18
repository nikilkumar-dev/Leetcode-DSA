class Solution {
    public int majorityElement(int[] nums) {
        int freq = 0;
        int element = 0;
        for (int x : nums) {
            if (freq == 0) {
                freq = 1;
                element = x;
            } else if (x == element) {
                freq++;
            } else {
                freq--;
            }
        }

        int count=0;
        for (int i = 0; i < nums.length; i++) {
            if(nums[i]==element){
                count++;
            }
        }

        if(count>nums.length/2){
            return element;
        }
 
        return -1;
    }
}