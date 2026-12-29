class Solution {
    public boolean searchMatrix(int[][] matrix, int target) {
        int row = matrix.length;
        int col = matrix[0].length;
        int start = 0 , end = (row*col) - 1;
        while(start<=end){
            int mid = start + (end-start)/2;
            int index = mid;
            int row_index = index/col;
            int col_index =  index%col;
            int value = matrix[row_index][col_index];
            if(value==target){
                return true;
            }
            else if(value<target){
                start = mid+1;
            }
            else{
                end= mid-1;
            }
        }
        return false;
    }
}