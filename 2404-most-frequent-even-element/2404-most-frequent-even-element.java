class Solution {
    public int mostFrequentEven(int[] nums) {
        int[] freq = new int[100001];

        for (int x : nums) {
            freq[x]++;
        }

        int max = 0;
        int ans = -1;

        for (int i = 0; i <= 100000; i += 2) {
            if (freq[i] > max) {
                max = freq[i];
                ans = i;
            }
        }

        return ans;
    }
}