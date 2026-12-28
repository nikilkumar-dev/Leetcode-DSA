class Solution {
    public List<Integer> findDisappearedNumbers(int[] nums) {
        List<Integer> list = new ArrayList<>();
        // int freq[] = new int[nums.length + 1];

        for (int i = 0; i < nums.length; i++) {
            int num = Math.abs(nums[i]);
            int index=num-1;    

            if(nums[index] >0 ){
                nums[index] = -nums[index];
            } 
        }

        for(int i=0;i<nums.length;i++){
            if(nums[i] > 0 ){
                list.add(i+1);
            }
        }

        return list;
    }
}