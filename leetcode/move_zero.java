package leetcode;
import java.util.Arrays;

public class move_zero {
    void move(int[] arr){
        int n=arr.length;
        int j=0;
        
        for(int i=0;i<=n-1;i++){
            if(arr[i]!=0){
                int temp=arr[i];
                arr[i]=arr[j];
                arr[j]=temp;
                j++;
            }
        }
        System.out.println(Arrays.toString(arr));
    }
    void main() {
        move_zero mz=new move_zero();
        int[] arr={1,2,0,4,0,5,0,0,6,7};
        mz.move(arr);
    }
}
