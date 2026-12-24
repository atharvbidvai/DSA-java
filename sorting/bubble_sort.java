import java.util.Arrays;

public class bubble_sort {
    void sorting(int[] arr){
        int n=arr.length;

        for (int i=n-1;i>=1;i--){
            for(int j=0;j<=i-1;j++){
                if(arr[j]>arr[j+1]){

                    int temp=arr[j];
                    arr[j]=arr[j+1];
                    arr[j+1]=temp;
                }
                
        }
        System.out.println(Arrays.toString(arr));
    }
    }
    void main() {
        bubble_sort bs=new bubble_sort();
        int[] n={1,7,5,4,3,9,8,0};
        bs.sorting(n);
    }
}


