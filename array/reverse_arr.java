package array;
import java.util.Arrays;

public class reverse_arr {
    void f(int[] n, int i){
        int r=n.length;
        
    for(int l=0;i<n.length;i++){
        int temp=0;
        if(i>=r/2){
            return ;
        }
        temp=n[r-i-1];
        n[r-i-1]=n[i];
        n[i]=temp;
        }
        
        f(n,i+1);
    }

    void main() {
        
        reverse_arr f1=new reverse_arr();
       
        int [] n={9,8,7,6,5,4,3,2,1};
        f1.f(n,0);
        System.out.println(Arrays.toString(n));
    }
}
