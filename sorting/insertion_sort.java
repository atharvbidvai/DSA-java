import java.util.Arrays;

public class insertion_sort {
    void insetion(int[] arr){
        int n=arr.length;
     for(int i=0;i<=n-1;i++){
        int j=i;
            while(j>0 && arr[j-1]>arr[j]){
                 int temp=arr[j-1];
                   arr[j-1]=arr[j];
                   arr[j]=temp;
                    j--;
            }
             
        
     }
     System.out.println(Arrays.toString(arr));
    }

    void main() {
        insertion_sort is = new insertion_sort();
        int[] n={1,6,5,4,3,2,8,9,7,12,11};
        is.insetion(n);
    }
}
