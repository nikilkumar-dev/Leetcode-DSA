class Solution {
    public int lengthOfLastWord(String s) {
        int count = 0;
        char ch[] = s.trim().toCharArray();
        

        for (int i = ch.length - 1; i >= 0; i--) {
            if(ch[i]==' '){
                break;
            }else{
                count++;
            }

        }
        return count;
    }
}