class Solution {
    public List<Integer> majorityElement(int[] nums) {
        List<Integer> list = new ArrayList<>();
        int ans1 = Integer.MIN_VALUE;
        int ans2 = Integer.MIN_VALUE;
        int freq1 = 0;
        int freq2 = 0;

        for (int i = 0; i < nums.length; i++) {
            if (freq1 == 0 && ans2 != nums[i]) {
                freq1 = 1;
                ans1 = nums[i];
            } else if (ans1 == nums[i]) {
                freq1++;
            } else if (freq2 == 0 && ans1 != nums[i]) {
                freq2 = 1;
                ans2 = nums[i];
            } else if (ans2 == nums[i]) {
                freq2++;
            } else {
                freq1--;
                freq2--;
            }
        }

        freq1=0;
        freq2=0;
        for(int i=0;i<nums.length;i++){
            if(nums[i]==ans1){
                freq1++;
            } else if(nums[i]==ans2){
                freq2++;
            }
        }
        if(freq1>nums.length/3) list.add(ans1);
        
        if(freq2>nums.length/3) list.add(ans2);

        return list;
    }
}