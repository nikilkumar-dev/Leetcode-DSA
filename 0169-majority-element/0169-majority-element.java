class Solution {
    public int majorityElement(int[] nums) {
        HashMap<Integer, Integer> map = new HashMap<>();

        for (int x : nums) {
            map.put(x, map.getOrDefault(x, 0) + 1);
        }
        int max=0;
        int temp=0;
        for (int x :nums) {
            if(map.get(x)>max){
                max=map.get(x);
                temp=x;
            }
        }
        return temp;
    }
}