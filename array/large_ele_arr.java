package array;

public class large_ele_arr {
    void main() {
        int[] arr={3,4,5,7,9,2,1,4};
        int max_number=0;
        for(int i=0; i<arr.length; i++){
            if(arr[i]>max_number){
                max_number=arr[i];
            }
        }
        System.out.println("Max number is: "+max_number);
    }
    
}
