class Solution {
    public boolean isValidSudoku(char[][] board) {
        Set<String> digits = new HashSet<String>();
        for(int i =0;i<9;i++){
            for(int j =0;j<9;j++){
                char num = board[i][j];
                if(num != '.'){
                    if(!digits.add(num+"at row"+i) || !digits.add(num+"at col"+j) 
                     || !digits.add(num+"at box"+i/3+"-"+j/3)){
                        return false;
                    }
                }
            }
        }
        return true;
    }
}
