import java.util.PriorityQueue;

public class KthLargestElement {
    public static void main(String[] args) {
        PriorityQueue<Integer> pq=new PriorityQueue<>();
        int nums[]={8,6,9,1,5,4};
        for(int num:nums){
            pq.add(num);
            if(pq.size()>3)
               pq.poll();
              
           
            
        }
        
        System.out.println(pq.peek());
    }
}
