class Solution {
    public int commonFactors(int a, int b) {
        int smaller = 0;

        if (a > b) {
            smaller = b;
        } else {
            smaller = a;
        }

        int count = 0;
        for (int i = 1; i <= smaller; i++) {
            if (a % i == 0 && b % i == 0) {
                count++;
            }
        }
        
        return count;
    }
}