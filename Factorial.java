public class Factorial{
    public static void main(String []  args){
        int n =6;
        long factorial=1;
        int i;
        for(i=1;i<=n;i++){
            factorial*=i;
        }
         System.out.println(factorial);
    }
}