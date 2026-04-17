public class ContainerWithMostWater {
    public static void main(String[] args) {
        int container[] = {1,8,6,2,5,4,8,3,7};
        int maxWater = 0;

        int left = 0;
        int right = container.length - 1;

        while (left < right) {
            int height = Math.min(container[left], container[right]);
            int currWater = height * (right - left);

            maxWater = Math.max(maxWater, currWater);

            if (container[left] < container[right]) {
                left++;   
            } else {
                right--; 
            }
        }

        System.out.println(maxWater);
    }
}