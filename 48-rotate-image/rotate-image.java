class Solution {
    public void rotate(int[][] matrix) {
        // Transpose of a matrix:
        int row = matrix.length;
        int col = matrix[0].length;
        for(int i = 0 ; i<row ; i++){
            for(int j = i ; j<col ; j++){
                int num1 = matrix[i][j] , num2 = matrix[j][i];
                num1 = num1 + num2;
                num2 = num1 - num2;
                num1 = num1 - num2;
                matrix[i][j] = num1;
                matrix[j][i] = num2;
            }
        }

        // Reverse each rows:
        for(int i = 0 ; i<row ; i++){
            int start = 0 , end = col-1;
            while(start<end){
                int num1 = matrix[i][start] , num2 = matrix[i][end];
                num1 = num1 + num2;
                num2 = num1 - num2;
                num1 = num1 - num2;
                matrix[i][start] = num1;
                matrix[i][end] = num2;
                start++;
                end--;

            }
        }
        
    }
}