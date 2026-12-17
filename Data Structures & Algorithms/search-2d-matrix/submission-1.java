class Solution {
    public boolean searchMatrix(int[][] matrix, int target) {
        int m=matrix.length,n=matrix[0].length;
        int row=0;
        while(row<m){
            int i=0,j=n-1;
            if(target>matrix[row][j])row++;
            else{
                
                while(i<=j){
                    int mid=(i+j)/2;
                    if(matrix[row][mid]==target)return true;
                    if(matrix[row][mid]>target)j--;
                    else i++;
                }
                row++;
            }
        }
        return false;
    }
}
