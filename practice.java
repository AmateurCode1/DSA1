import java.util.*;

public class practice {

    public static int[] Searching(int[][] matrix, int rows, int cols, int key){
        for(int i=0; i < rows; i++){
            for(int j=0; j < cols; j++){
                if(matrix[i][j] == key){
                    return new int[]{i, j};
                }
            }
        }
        return new int[]{-1, -1};
    }
    public static void main(String[] args){
        
        int[][] mtrx = {
            {1,2,3,12},
            {2,23,4,8,},
            {14,8,27,9}
        };
        
        // System.out.println("Enter the elements of the matrix: ");
        // Scanner sc = new Scanner(System.in);
        // for(int i=0; i < 3; i++){
        //     for(int j=0; j < 4; j++){
        //         mtrx[i][j] = sc.nextInt();
        //     }
        // }
        for(int i=0; i < 3; i++){
            for(int j=0; j < 4; j++){
                System.out.print(mtrx[i][j] + " ");
            }
            System.out.println();
        }
        System.out.println(Arrays.toString(Searching(mtrx, 3, 4, 9)));
    }
}
