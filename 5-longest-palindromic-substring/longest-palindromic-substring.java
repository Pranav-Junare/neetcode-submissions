class Solution {
    public String longestPalindrome(String s) {
        int start=0;
        int len=1;
        if(s.length()==0)return "";
        for(int i=0;i<s.length()-1;i++){
            for(int j=i+1;j<s.length();j++){
                if(s.charAt(i)==s.charAt(j)){
                    boolean palindrome = isPalindrome(s.substring(i, j+1));
                    if(palindrome && j-i+1>len){
                        start=i;
                        len = j-i+1;
                    }
                }
            }
        }
        return s.substring(start, start+len);
    }
    boolean isPalindrome(String str){
        int l=0,r=str.length()-1;
        while(l<=r){
            if(str.charAt(l)!=str.charAt(r))
                return false;
            l++;r--;
        }
        return true;
    }
}