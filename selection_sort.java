import java.util.Arrays;

public class selection_sort {
    void sorting(int[] arr){
        int n=arr.length;
        int min;
        for (int i=0;i<n-1;i++){
            min=i;
            for(int j=i+1;j<n;j++){
                
                if(arr[min]>arr[j]){
                   min=j;
                }
            }
            int temp=arr[i];
                   arr[i]=arr[min];
                   arr[min]=temp;
        }
        System.out.println(Arrays.toString(arr));
    }
    void main() {
        selection_sort ss=new selection_sort();
        int[] n={1,7,5,4,3,9,8,0};
        ss.sorting(n);
    }
}
