import java.util.Arrays;

public class Maze {
    public static int mazeAns(int r,int c,int arr[][],int dp[][]){
        if(r==arr.length-1 && c==arr[0].length-1){
            return arr[r][c];
        }
        if(dp[r][c]!=-1){
            return dp[r][c];
        }
        int down=Integer.MAX_VALUE;
        if(r<arr.length-1){
            down=mazeAns(r+1, c, arr, dp);
        }
        int right=Integer.MAX_VALUE;
        if(c<arr[0].length-1){
            right=mazeAns(r, c+1, arr, dp);
        }
        dp[r][c]=arr[r][c]+Math.min(right,down);
        return dp[r][c];
    }
    public static void main(String[] args) {
        int mazeArray[][]={{1,2},{1,1}};
        int dp[][]=new int[mazeArray.length][mazeArray[0].length];
        for(int i=0;i<dp.length;i++){
            Arrays.fill(dp[i], -1);
        }
        System.out.println(mazeAns(0,0,mazeArray,dp));
    }
}
