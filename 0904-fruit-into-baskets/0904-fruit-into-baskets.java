class Solution {
    public int totalFruit(int[] fruits) {
        int n = fruits.length;
        int left = 0;
        int maxlen = 0;
        HashMap<Integer,Integer> map = new HashMap<>();
        for(int right = 0; right<n;right++){
            int result = fruits[right];
            map.put(result, map.getOrDefault(result, 0) + 1);
            while(map.size()>2){
                int fruit = fruits[left];
                map.put(fruit,map.get(fruit)-1);
                if(map.get(fruit)==0){
                    map.remove(fruit);
                }
                left++;
            }
            maxlen = Math.max(maxlen,right-left+1);
        }
        return maxlen;
    }
}