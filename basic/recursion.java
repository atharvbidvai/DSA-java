package basic;
public class recursion {
    //recursion with backtracking
    public static void f1(int i,int n){
        
        if(i<1){
            return ;
        }
        f1(i-1,n);
        System.out.println(i); 
    }

    public static void main(String[] args) {
        recursion b1=new recursion();
        b1.f1(3, 1);
    }
}
