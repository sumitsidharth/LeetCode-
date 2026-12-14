class Solution {
    public String replaceDigits(String s) {
        int n = s.length();
        char[] ans = s.toCharArray();
        for(int i=0;i<n;i++){
            char ch = s.charAt(i);
            if(Character.isDigit(ch)){
                int value = ch - '0';
                ans[i] = (char)(s.charAt(i-1)+value);
            }
        }
        return new String(ans);
    }
}