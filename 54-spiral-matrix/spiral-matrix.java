class Solution {
    public List<Integer> spiralOrder(int[][] matrix) {
        List<Integer> arr = new ArrayList<>();
        if (matrix == null || matrix.length == 0 || matrix[0].length == 0) {
            return arr;
        }

        int direction = 0;
        int row = matrix.length;
        int col = matrix[0].length;
       int top = 0;
       int right = col-1;
       int bottom = row-1;
       int left = 0;

       while(top<=bottom && left <= right){
        if(direction == 0){
            //left to right
            for(int j = left;j<=right;j++){
                arr.add(matrix[top][j]);
            }
            direction = 1;
            top++;
        }else if(direction == 1){
            //top to bottom
            for(int i = top; i<= bottom;i++){
                arr.add(matrix[i][right]);
            }
            direction = 2;
            right--;
        }else if(direction == 2){
            for(int j = right;j>=left;j--){
                arr.add(matrix[bottom][j]);
            }
            direction = 3;
            bottom--;
        }else{
            for(int i=bottom;i>=top;i--){
                arr.add(matrix[i][left]);
            }
            left++;
            direction = 0;
        }

       }
       return arr;

    }
}