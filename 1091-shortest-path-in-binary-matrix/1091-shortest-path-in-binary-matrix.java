class Solution {
    public int shortestPathBinaryMatrix(int[][] grid) {
        Queue<int[]> queue=new LinkedList<>();
                if(grid[0][0]==1 || grid[grid.length-1][grid[0].length-1]==1){
                    return -1;
                }
                queue.offer(new int[]{0,0,1});
                grid[0][0] = 1;
                
        
        while(!queue.isEmpty()){
            int []cell=queue.poll();
            int row=cell[0];
            int col=cell[1];
            int dist=cell[2];
            if(row==grid.length-1 && col==grid[0].length-1){
                return dist;
            }
            int[]delrow={-1,-1,-1,0,0,1,1,1};
            int[]delcol={-1,0,1,-1,1,-1,0,1};
            for(int k=0;k<8;k++){
                int nr=row+delrow[k];
                int nc=col+delcol[k];
                if(nr>=0 && nr<grid.length && nc>=0 && nc<grid[0].length){
                    if(grid[nr][nc]==0){
                        queue.offer(new int[]{nr,nc,dist+1});
                        grid[nr][nc]=1;
                    }
                }
            }
        }
        return -1;
    }
}