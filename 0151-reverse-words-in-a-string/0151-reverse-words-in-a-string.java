class Solution {
    public static void reverse(String str[],int low,int high){
        while(low<high){
            String temp=str[low];
            str[low]=str[high];
            str[high]=temp;
            low++;
            high--;
        }    
    }

    public String reverseWords(String s) {
        String str[]=s.trim().split("\\s+");
        reverse(str,0,str.length-1);

        return String.join(" ",str);        
    }
}