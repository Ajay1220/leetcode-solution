class Solution {
    List<List<String>> res = new ArrayList<>();
    static char data[][];
    public List<List<String>> solveNQueens(int n) {
        data = new char[n][n];
        for(int i=0; i <n;i++){
            for(int j=0;j<n;j++){
                data[i][j] = '.';
            }
        }
        fun(0,n);
        return res;
    }
    void fun(int row,int n){
        if(row == n){
            List<String> temp = new ArrayList<>();
            for(int i=0;i<n;i++){
                temp.add(new String(data[i]));
            }
            res.add(temp);
            return;
        }else{
            for(int i=0;i<n;i++){
                if(safe(row,i,n)){
                    data[row][i] = 'Q';
                    fun(row+1,n);
                    data[row][i] = '.';
                }
            }
        }
    }
    static boolean safe(int row,int col,int n){
        for(int i=0;i<n;i++){
            if(data[row][i] == 'Q'){
            return false;
        }
        }
    
    for(int i=0;i<n;i++){
        if(data[i][col] == 'Q'){
            return false;
        }
    }
    for(int i=row,j=col;j >= 0 && i>=0;i--,j--){
        if(data[i][j] == 'Q'){
            return false;
        }
    }
    for(int i = row,j = col; i>=0 && j<n;i--,j++){
        if(data[i][j] == 'Q'){
            return false;
        }
    }
    return true;
    }
    
}