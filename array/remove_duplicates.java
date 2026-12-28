package array;

import java.util.LinkedHashSet;

public class remove_duplicates {         
//refmove duplicates from array using two pointers
    void remove(int[] arr){

    int left = 0;
    for (int right = 1; right < arr.length; right++) {
        if (arr[left] != arr[right]) {
            left++;
            arr[left] = arr[right];
        }
    }

    for (int i = 0; i <= left; i++) {
        System.out.print(arr[i] + " ");
    }
}
    
    void main() {
        remove_duplicates rd =new remove_duplicates();
        int[] arr={1,1,2,3,3,4,4};
        rd.remove(arr);
    }
}
