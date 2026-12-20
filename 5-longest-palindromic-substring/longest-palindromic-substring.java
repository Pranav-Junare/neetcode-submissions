class Solution {
    public String longestPalindrome(String s) {

        if (s == null || s.length() == 0) return "";

        int start = 0;
        int maxLen = 0;

        for(int i=0;i<s.length();i++){
            // Even
            int len1 = expand(s, i, i+1);

            // Odd
            int len2 = expand(s,i,i);

            int len = Math.max(len1, len2);

            if(maxLen<len){
                start = i-(len-1)/2;
                maxLen = len;
            }
        }
        return s.substring(start, start+maxLen);
    }

    int expand(String s, int l, int r){
        while(l>=0 && r <s.length() && s.charAt(l)==s.charAt(r)){
            l--;r++;
        }
        return r-l-1;
    }
}