package basic;
public class factorial {


    int f(int n,int fact){
        if(n==0){
            System.out.print(fact);
            return 0;
        }
        return f(n-1,fact*n);
        
    }
    void main() {
        factorial f1=new factorial();
        int n=5;
        int fact=1;
        f1.f(n,fact);
    }
}
