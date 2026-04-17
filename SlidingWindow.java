public class SlidingWindow {
    public static void main(String[] args) {
        int window[] = {1,6,4,9,7,1,5,11,12};
        int size = 3;

        int sum = 0;
        for(int i = 0; i < size; i++){
            sum += window[i];
        }

        int maxSum = sum;
        int left = 0;

        for(int j = size; j < window.length; j++){
            sum += window[j] - window[left++];
            maxSum = Math.max(maxSum, sum);
        }

        System.out.println(maxSum);
    }
}