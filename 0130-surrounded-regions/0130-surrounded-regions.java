class Solution {
    public void solve(char[][] board) {
        if(board.length==0) return;
        Queue<int[]> queue=new LinkedList<>();
        for(int i=0;i<board.length;i++){
            for(int j=0;j<board[0].length;j++){
                if(i==0 || i==board.length-1 || j==0 || j==board[0].length-1){
                    if(board[i][j]=='O'){
                        board[i][j]='T';
                        queue.offer(new int[]{i,j});
                    }
                }
            }
        }
        while(!queue.isEmpty()){
            int[]cell=queue.poll();
            int row=cell[0];
            int col=cell[1];
            int[]dr={-1,1,0,0};
            int[]dc={0,0,-1,1};
            for(int k=0;k<4;k++){
                int nr=row+dr[k];
                int nc=col+dc[k];
                if(nr>=0 && nr<board.length && nc>=0 && nc<board[0].length){
                    if(board[nr][nc]=='O'){
                        board[nr][nc]='T';
                        queue.offer(new int[]{nr,nc});
                    }
                }
            }
        }
          for(int i = 0; i < board.length; i++) {
            for(int j = 0; j < board[0].length; j++) {

                if(board[i][j] == 'O') {
                    board[i][j] = 'X';
                }
                else if(board[i][j] == 'T') {
                    board[i][j] = 'O';
                }
            }
        }
    }
}