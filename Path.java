public class Path {
    public static void pathPrint(int r,int c,String s){
         if(r==0&& c==0){
            System.out.println(s);
            return;
         }
         if(r>0){
            pathPrint(r-1, c, s+'D');
         }
         if(c>0){
            pathPrint(r, c-1, s+'R');
         }
    }
    public static void main(String[] args) {
        pathPrint(2, 2, "");
    }
}
