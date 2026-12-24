package basic;
public class fibonacci {

    int fib(int n){
        if(n<=1){
            return n;
        }
       int last = fib(n-1);
        int slast = fib(n-2);
        
        return last + slast;
    }
    public static void main(String[] args) {
        fibonacci f=new fibonacci();
        System.out.println(f.fib(5));

    }
}
