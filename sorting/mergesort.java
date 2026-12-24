import java.util.ArrayList;
import java.util.Arrays;

public class mergesort {

    void merge(int[] arr , int low , int mid , int high){
        ArrayList<Integer> temp = new ArrayList<>();

        int left=low;
        int right = mid + 1;

        while(left <= mid && right <= high ){
            if(arr[left]<=arr[right]){
                temp.add(arr[left]);
                left++;
            }
            else{
                temp.add(arr[right]);
                right++; 
            }
        }
        while(left<=mid){
            temp.add(arr[left]);
                left++;
        }
        while(right <= high){
            temp.add(arr[right]);
                right++;
        }
        for(int i=low;i<=high;i++){
            arr[i]=temp.get(i-low);
        }

        System.out.println(Arrays.toString(arr));
    }

void sort(int[] arr, int low , int high){
    if(low>=high){
        return;
    }
    int mid = (low + high)/2;
    sort(arr,low,mid);
    sort(arr, mid+1, high);
    merge(arr, low, mid, high);


}


    void main() {
        mergesort ms=new mergesort();
        int[] arr={4,3,5,2,6,7,0,9,8,1};
        int low = 0;
        int high=arr.length-1;
        ms.sort(arr, low ,high);
    }
    
}
