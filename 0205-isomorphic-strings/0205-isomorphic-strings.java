// class Solution {
//     public boolean isIsomorphic(String s, String t) {
//         if(s.length() != t.length()){
//             return false;
//         }

//         HashMap<Character,Character> map = new HashMap<>();

//         for(int i=0;i<s.length();i++){
//             char org = s.charAt(i);
//             char rep = t.charAt(i);

//             if(!map.containsKey(org)){
//                 if(map.containsValue(rep)){
//                     return false;
//                 } else {
//                     map.put(org,rep);
//                 }
//             }else{
//                 char mappedChar = map.get(org);
//                 if(mappedChar != rep){
//                     return false;
//                 }
//             }
//         }
//         return true;
//     }
// }

class Solution {
    public boolean isIsomorphic(String s, String t) {

        if(s.length() != t.length()){
            return false;
        }

        int[] map1 = new int[65536];
        int[] map2 = new int[65536];

        for(int i = 0; i < s.length(); i++){

            char a = s.charAt(i);
            char b = t.charAt(i);

            if(map1[a] != map2[b]){
                return false;
            }

            map1[a] = i + 1;
            map2[b] = i + 1;
        }

        return true;
    }
}