class Solution {
    public int lengthOfLongestSubstring(String s) {
        int n = s.length();
        int left = 0;
        int maxlen = 0;
        int[] freq = new int[128];
        for(int right=0;right<n;right++){
            char ch = s.charAt(right);
            freq[ch]++;
            while(freq[ch]>1){
                char ex = s.charAt(left);
                freq[ex]--;
                left++;
            }
            maxlen = Math.max(maxlen,right-left+1);
        }
        return maxlen;
    }
}