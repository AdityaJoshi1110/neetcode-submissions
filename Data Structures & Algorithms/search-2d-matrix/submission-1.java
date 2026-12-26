class Solution {
    public boolean searchMatrix(int[][] matrix, int target) {
        if (matrix == null || matrix.length == 0 || matrix[0].length == 0) {
            return false;
        }
        int rows = matrix.length;       // number of rows
        int columns = matrix[0].length; 
        int top = 0;
        int bottom = rows-1;
        while(top<=bottom)
        {
            int row = (top+bottom)/2;
            if(target > matrix[row][columns-1]){
                top =row+1;
            }
            else if (target < matrix[row][0])
            {
                bottom = row-1;
            }
            else{
                break;
            }
        }
        if (!(top <= bottom)) {
            return false;
        }
        int row = (top + bottom) / 2;
        int l = 0, r = columns - 1;
        while (l <= r) {
            int m = (l + r) / 2;
            if (target > matrix[row][m]) {
                l = m + 1;
            } else if (target < matrix[row][m]) {
                r = m - 1;
            } else {
                return true;
            }
        }
        return false;
    }
}
