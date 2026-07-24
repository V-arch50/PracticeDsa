package Secondweek;

import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.Test;


public class DiagonalProblem {
    @Test
    public void firsttestcase(){
        int[][] test1 = {{1,2,3},{4,5,6},{7,8,9}};
        DiagonalProblem dp = new DiagonalProblem();
        int actual = dp.diagonalSum(test1);
        assertEquals(25,actual);
    }
    @Test
    public void secondtestcase() {
        int[][] test2 = {{1,1,1,1},{1,1,1,1},{1,1,1,1},{1,1,1,1}};
        DiagonalProblem dp = new DiagonalProblem();
        int actual = dp.diagonalSum(test2);
        assertEquals(8, actual);
    }

    public int diagonalSum(int [][] mat){
        int n = mat.length;
        int sum = 0;

        for(int i = 0; i<n; i++){
            sum += mat[i][i];
            sum +=mat[i][n-1-i];
        }
        if(n%2 != 0){
            sum -= mat[n/2][n/2];
        }
        return sum;
    }

}
