class Solution {

    public static void reverse(char ch[], int low, int high) {
        while (low < high) {
            char temp = ch[low];
            ch[low] = ch[high];
            ch[high] = temp;

            low++;
            high--;
        }
    }

    public String reverseStr(String s, int k) {
        char ch[] = s.toCharArray();

        for (int i = 0; i < ch.length; i += 2 * k) {
            int low = i;
            int high = Math.min(i + k - 1, ch.length - 1);

            reverse(ch, low, high);
        }

        return new String(ch);
    }
}