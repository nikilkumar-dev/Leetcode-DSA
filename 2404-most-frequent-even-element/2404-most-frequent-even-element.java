class Solution {
    public int mostFrequentEven(int[] nums) {
        HashMap<Integer, Integer> map = new HashMap<>();

        for (int x : nums) {
            map.put(x, map.getOrDefault(x, 0) + 1);
        }

        int maxFreq = 0;
        int ans = -1;

        for (int x : map.keySet()) {
            if (x % 2 == 0) {
                int freq = map.get(x);

                if (freq > maxFreq || (freq == maxFreq && x < ans)) {
                    maxFreq = freq;
                    ans = x;
                }
            }
        }

        return ans;
    }
}