class Solution {
    public int[][] flipAndInvertImage(int[][] image) {
        int l = image.length;
        System.out.println(l);
        for (int i = 0; i < l ; i++) {

            for (int j = 0; j < l/2; j++) {
                int t = image[i][j];
                image[i][j] = image[i][l-j-1];
                image[i][l-j-1] =t;
            }
            for (int j = 0; j < l; j++) {
                image[i][j] = image[i][j]^1;
            }
        }

        return image;
    }
}