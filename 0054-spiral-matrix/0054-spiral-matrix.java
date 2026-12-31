class Solution {
    public List<Integer> spiralOrder(int[][] matrix) {
        int m = matrix.length , n = matrix[0].length;
        List<Integer> result = new ArrayList<>();
        int top = 0 , bottom = m-1 , left = 0 , right = n-1;
        
        while(top<=bottom && left <= right){
            //Left -> Right
            for(int i = left ; i<=right ; i++){
                result.add(matrix[top][i]);
            }
            top++;
            // Top -> Bottom
            for(int j = top ; j <= bottom ; j++){
                result.add(matrix[j][right]);
            }
            right--;
            //Right -> Left
            if(top<= bottom){
                for(int i=right ; i>=left ; i--){
                    result.add(matrix[bottom][i]);
                }
                bottom--;
            }
            // Bottom -> Top
            if(left<=right){
                for(int j=bottom;j>= top ; j--){
                    result.add(matrix[j][left]);
                }
                left++;
            }
        }
        return result;
    }
}