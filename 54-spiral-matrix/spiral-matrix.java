class Solution {
    public List<Integer> spiralOrder(int[][] matrix) {
      List<Integer> list=new ArrayList<>();
      int startrow=0;
      int endrow=matrix.length-1;
      int startcol=0;
      int endcol=matrix[0].length-1;
      while(startrow<=endrow&&startcol<=endcol){
        //left to right topelement
        for(int i=startcol;i<=endcol;i++){
            list.add(matrix[startrow][i]);
        }
        startrow++;
        //RIGHTSIDE COL
        for(int j=startrow;j<=endrow;j++){
            list.add(matrix[j][endcol]);
        }
        endcol--;
        if(startrow<=endrow){
            //bottom right to left
            for(int i=endcol;i>=startcol;i--){
                list.add(matrix[endrow][i]);
            }
            endrow--;
        }
        if(startcol<=endcol){
            //bottom to up left side
            for(int j=endrow;j>=startrow;j--){
                list.add(matrix[j][startcol]);
            }
            startcol++;
        }
      }
      return list;
    }
}