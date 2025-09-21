package Array;

public class TwoDimensional {
    public static void main(String[] args) {

        int[][] matrices = {
                            {1,2,3},    // [0,0],[0,1],[0,2]
                            {4,5,6},    // [1,0],[1,1],[1,2]
                            {7,8,9}     // [2,0],[2,1],[2,2]
                          };

        for (int i=0; i<=matrices.length-1; i++){
            for (int j=0; j<= matrices.length-1; j++){
                System.out.print(matrices[i][j]+" ");
            }
            System.out.println();
        }
    }
}
