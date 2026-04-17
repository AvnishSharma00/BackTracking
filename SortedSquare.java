import java.util.Arrays;

public class SortedSquare {
    public static void main(String[] args) {
        int SortedSquare[]={-4,-3,1,2};
        int ans[]=new int[SortedSquare.length];
        int left=0;
        int right=SortedSquare.length-1;
        for(int j=SortedSquare.length-1;j>=0;j--){
             if(Math.abs(SortedSquare[left])>Math.abs(SortedSquare[right])){
                 ans[j]=SortedSquare[left]*SortedSquare[left];
                 left++;
              }else{
                ans[j]=SortedSquare[right]*SortedSquare[right];
                right--;
              }
        }
             
             System.out.println(Arrays.toString(ans));
        }

    }

