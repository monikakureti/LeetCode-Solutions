class Solution {
    public int[][] flipAndInvertImage(int[][] image) {
        int res[][] = new int[image.length][image[0].length];
        for(int i=0;i<image.length;i++){
            int k=0;
            for(int j=(image[0].length)-1;j>=0;j--){
                res[i][k] = image[i][j];
                if(res[i][k] == 1){
                    res[i][k] = 0;
                }else{
                     res[i][k] = 1;
                }
                k++;
            }
        }
        return res;
    }

}