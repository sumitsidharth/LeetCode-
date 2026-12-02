class Solution {
//     public String reverseWords(String s) {
//         String[] arr = s.trim().split("\\s+");
//         int n = s.length();
//         int start = 0;
//         int end = n-1;
//         while(start<=end){
//             String temp = arr[start];
//             arr[start] = arr[end];
//             arr[end] = temp;
//             start++;
//             end --;
//         }
//         return String.join(" ", arr);
//     }
// }
    static String reverseWords(String s) {
        int n = s.length();
        String ans = "";
        // Reverse the entire string
        s = new StringBuilder(s).reverse().toString();
        for (int i = 0; i < n; i++) {
            String word = "";
            while (i < n && s.charAt(i) != ' ') {
                word += s.charAt(i);
                i++;
            }
            // Reverse each word
            word = new StringBuilder(word).reverse().toString();
            if (word.length() > 0) {
                ans += " " + word;
            }
        }
        return ans.substring(1);
    }
}