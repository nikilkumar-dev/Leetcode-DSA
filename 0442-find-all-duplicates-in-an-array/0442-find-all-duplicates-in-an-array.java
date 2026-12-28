class Solution {
    public List<Integer> findDuplicates(int[] nums) {
        int n = nums.length;
        List<Integer> list = new ArrayList<>();
        int ans[] = new int[100000 + 1];

        for (int i = 0; i < nums.length; i++) {
            ans[nums[i]]++;
        }

        for (int i = 0; i < ans.length; i++) {
            if(ans[i]==2){
                list.add(i);
            }   
        }

        return list;
    }
}