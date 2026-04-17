import java.util.Arrays;

public class PrefixSum {
    public static void main(String[] args) {
        int PrefixSum=0;
        int arr[]={1,2,3,4,5,6};
        int ans[]=new int[arr.length];
        for(int i=0;i<arr.length;i++){
            PrefixSum+=arr[i];
            ans[i]=PrefixSum;
        }
        System.out.println(Arrays.toString(ans));
    }
}
