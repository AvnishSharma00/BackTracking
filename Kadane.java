public class Kadane {
    public static void main(String[] args) {
        int arr[]={10,-5,25,30,-60,50};
        int currSum=0;
        int maxSum=0;
        for(int num:arr){
            currSum=Math.max(num,currSum+num);
            maxSum=Math.max(maxSum,currSum);
        }
        System.out.println(maxSum);
    }
}
