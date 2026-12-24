package leetcode;
import java.util.HashSet;

public class happy_number {

    public boolean happy(int n){
        HashSet<Integer> set = new HashSet<>();

        while(n!=1){
        if(set.contains(n)){
            return false;
        }
        set.add(n);
        int sum=0;
        while(n>0){
            
            int digit = n%10;
            sum+=digit*digit;
            n=n/10;
        }
        n=sum;
    }
        return true;
    }
    public static void main(String[] args) {
        happy_number hp=new happy_number();
        int n=2;
        System.out.println(hp.happy(n));
    }
}
