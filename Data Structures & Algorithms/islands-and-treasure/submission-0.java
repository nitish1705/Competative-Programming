class Solution {
    public void islandsAndTreasure(int[][] grid) {
        int n = grid.length;
        int m = grid[0].length;

        Queue<int[]> q = new LinkedList<>();

        for(int i = 0; i < n; i++){
            for(int j = 0; j < m; j++){
                if(grid[i][j] == 0){
                    q.add(new int[] {i,j});
                }
            }
        }

        int[][] diffs = {{0,1}, {0,-1}, {1,0}, {-1,0}};
        int level = 1;
        while(!q.isEmpty()){
            int size = q.size();
            while(size-- > 0){
                int[] temp = q.poll();
                for(int[] d : diffs){
                    int adjx = temp[0] + d[0];
                    int adjy = temp[1] + d[1];

                    if(adjx >= 0 && adjy >= 0 && adjx < n && adjy < m && grid[adjx][adjy] == Integer.MAX_VALUE){
                        grid[adjx][adjy] = level;
                        q.add(new int[] {adjx, adjy});
                    }
                }
            }
            level++;
        }
    }
}
