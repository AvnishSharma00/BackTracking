import java.util.ArrayList;
import java.util.Arrays;

public class MergeInterval {
    public static void main(String[] args) {
        int interval[][]={{1,3},{2,5},{1,2},{6,12}};
        Arrays.sort(interval,(a,b)->a[0]-b[0]);
        ArrayList<int[]> result=new ArrayList<>();
        for(int res[]:interval){
            if(result.isEmpty()){
                result.add(res);
            }else{
                int last[]=result.get(result.size()-1);
                if(last[1]>res[0]){
                    last[1]=Math.max(last[1],res[1]);
                }else{
                    result.add(res);
                }
            }
        }
        for(int res[]:result){
            System.out.println(res[0]+" "+res[1]);
        }
    }
}
