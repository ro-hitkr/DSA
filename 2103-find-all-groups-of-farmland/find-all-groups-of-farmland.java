class Solution {
    public int[][] findFarmland(int[][] land) {
        int m=land.length;
        int n = land[0].length;

       List<int[]> arr = new ArrayList<>();

        for(int i=0;i<m;i++){
            for(int j=0;j<n;j++){
                if((land[i][j]==0) ||
                (i>0 && land[i-1][j]==1) || 
                (j>0 && land[i][j-1]==1)){
                    continue;
                }
                    int x = i;
                    int y = j;

                    while(x+1<m && land[x+1][j]==1){
                        x+=1;
                    }

                    while(y+1<n && land[x][y+1]==1){
                        y+=1;
                    }
                    
                arr.add(new int[]{i,j,x,y});
            }
        }
        return arr.toArray(new int[arr.size()][]);
    }
}