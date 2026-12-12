class Solution {
    public List<List<String>> solveNQueens(int n) {
        ArrayList<List<String>> output = new ArrayList<>();

        char[][] nQueens = new char[n][n];
        for(int i=0;i<n;i++){
            Arrays.fill(nQueens[i],'.');
        }
        nQueens(n,output,nQueens,0);
        return output;
    }
    public static boolean isSafe(int n,char board[][],int row, int col){
        //verticle up
    for(int i=row-1;i>=0;i--){
        if(board[i][col]=='Q'){
            return false;
        }
    }
    //diagonal left up
    for(int i=row-1,j=col-1; i>=0 && j>=0; i--,j--){
        if(board[i][j]=='Q'){
            return false;
        }
    }
    //diagonal right up
    for(int i = row-1, j = col+1;i>=0 && j<board.length;i--,j++){
        if(board[i][j]=='Q'){
            return false;
        }
    }
    return true;
    }
    public static void nQueens(int n,List<List<String>> output,char board[][], int row){
      
        if(row==board.length){
           List<String> sol = new ArrayList<>();
           for(char rowArray[]:board){
            sol.add(new String(rowArray));
           }
           output.add(sol);
           return;
        }
        //column loop
        for(int j = 0;j<board.length;j++){
            if(isSafe(n,board, row,j)){
                board[row][j]='Q';
                nQueens(n,output,board, row+1);
                board[row][j] = '.';
            }
        }
        
    }
}