class Solution {
    public List<Integer> spiralOrder(int[][] matrix) {
        List<Integer> ans = new ArrayList<>();
        int left = 0 , right = matrix[0].length-1 , top = 0 , bottom = matrix.length-1;
        while(left<=right&&top<=bottom){
            for(int i= left ; i<=right ; i++){
            int value = matrix[top][i];
            ans.add(value);
        }
        top++;
        for(int i= top ; i<=bottom ; i++){
            int value = matrix[i][right];
            ans.add(value);
        }
        right--;
        if(top<=bottom){
            for(int i= right ; i>=left ; i--){
            int value = matrix[bottom][i];
            ans.add(value);
        }
        bottom--;
        }
        if(left<=right){
            for(int i= bottom ; i>=top ; i--){
            int value = matrix[i][left];
            ans.add(value);
        }
        left++;
        }
        }
        return ans;
        
    }
}