package array;
import java.util.LinkedHashSet;
public class check_arr_sorted{
    boolean check(int arr[]){
        int n=arr.length;
        int i=0;
        int j=i+1;
        for (i = 0 ; i< n-1; i++){
            if(arr[i]>arr[i+1]){
                return false;
            }
        }
        return true;
    }
    void remove_duplicates(int[] arr){
        int n=arr.length;
        LinkedHashSet<Integer> set=new LinkedHashSet<>();
        for(int i=0; i<n;i++){
            set.add(arr[i]);
        }
        System.out.println(set);
    }
     void main() {
        check_arr_sorted cas= new check_arr_sorted();
        int[] arr={1,2,3,4,5,6,6,7,7,7,8,9,9,9,9,9};
        System.out.println(cas.check(arr));
        cas.remove_duplicates(arr);
    }
    
}
