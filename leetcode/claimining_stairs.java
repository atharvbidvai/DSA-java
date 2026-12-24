package leetcode;
public class claimining_stairs {
    int climbing(int n){
        if(n==1 || n==0){
            return 1;
        }
        int f=climbing(n-1);
        int l=climbing(n-2);
        return f+l;
    }

    void main() {
        claimining_stairs cs= new claimining_stairs();
        System.out.println(cs.climbing(5));
        
    }
}
