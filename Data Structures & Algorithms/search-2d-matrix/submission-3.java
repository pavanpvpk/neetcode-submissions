class Solution {
    public boolean searchMatrix(int[][] matrix, int target) {

        int r =  matrix.length, c = matrix[0].length;

        int lo = 0, hi = r*c-1;

        while(lo <= hi) {
            int mid = lo + (hi-lo)/2;

            if(matrix[mid/c][mid%c] == target) {
                return true;
            }

            if(matrix[mid/c][mid%c] < target) {
                lo = mid+1;
            } else {
                hi = mid-1;
            }

        }

        return false;
        
    }
}
