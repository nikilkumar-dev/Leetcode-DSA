class Solution {
    public void sortColors(int[] nums) {
        //count 0 ,1 and 2
        int count_0 = 0;
        int count_1 = 0;
        int count_2 = 0;

        for (int x : nums) {
            if (x == 0)
                count_0++;
            else if (x == 1)
                count_1++;
            else
                count_2++;
        }

        //fill 0 
        for (int i = 0; i < count_0; i++) {
            nums[i] = 0;
        }
        //fill 1 
        for (int i = count_0; i < count_0 + count_1; i++) {
            nums[i] = 1;
        }
        //fill 2 
        for (int i = count_0 + count_1; i < nums.length; i++) {
            nums[i] = 2;
        }

    }
}