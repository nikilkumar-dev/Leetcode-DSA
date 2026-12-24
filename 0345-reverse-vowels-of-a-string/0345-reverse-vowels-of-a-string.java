class Solution {

    static boolean isVowel(char ch) {

        switch (ch) {
            case 'a':
                return true;
            case 'A':
                return true;
            case 'e':
                return true;
            case 'E':
                return true;
            case 'I':
                return true;
            case 'i':
                return true;
            case 'o':
                return true;
            case 'O':
                return true;
            case 'u':
                return true;
            case 'U':
                return true;
        }
        return false;

    }

    public String reverseVowels(String s) {
        char ch[] = s.toCharArray();

        int low = 0;
        int high = ch.length - 1;
        while (low < high) {
            if (isVowel(ch[low]) && isVowel(ch[high])) {
                char temp = ch[low];
                ch[low] = ch[high];
                ch[high] = temp;
                low++;
                high--;
            } else if (isVowel(ch[low]) == true && isVowel(ch[high]) == false) {
                high--;
            } else if (!isVowel(ch[low]) && isVowel(ch[high]) == true) {
                low++;
            } else {
                low++;
                high--;

            }
        }

        return new String(ch);
    }
}