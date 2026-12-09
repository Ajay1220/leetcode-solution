class Solution {
    int count = 0;
    char data[][];
    public int totalNQueens(int n) {
        data = new char[n][n];
        for(int i=0;i<n;i++){
            for(int j=0;j<n;j++){
                data[i][j] = '.';
            }
        }
        fun(0,n);
        return count;  
    }
    void fun(int row,int n){
        if(row == n){
            count++;
            return;
        }
         for(int col =0;col<n;col++){
            if(safe(row,col,n)){
                data[row][col] = 'Q';
                fun(row + 1,n);
                data[row][col] = '.';
            }
         }
        }
        boolean safe(int row,int col,int n){
            for(int i=0;i<row;i++){
                if(data[i][col] == 'Q')
                return false;
            }
            for(int i = row-1,j=col-1; i>=0 && j>=0; i--,j--){
                if(data[i][j] == 'Q')
                    return false;
            }
             for(int i = row-1,j=col+1; i>=0 && j<n; i--,j++){
                if(data[i][j] == 'Q')
                    return false;
                
        }
        return true;
    }
}