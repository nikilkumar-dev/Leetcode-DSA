class Solution {
    public static String reverse(String str) {
        char ch[] = str.toCharArray();
        int low = 0;
        int high = ch.length - 1;

        while (low < high) {
            char temp = ch[low];
            ch[low] = ch[high];
            ch[high] = temp;
            low++;
            high--;
        }
        return new String(ch);
    }

    public String reverseWords(String s) {
        String str[]=s.trim().split("\\s+");

        for(int i=0;i<str.length;i++){
            str[i]=reverse(str[i]);
        }

        return String.join(" ",str);
    }
}