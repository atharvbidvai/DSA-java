package leetcode;
import java.util.Arrays;

public class colorsort {
    
    public void sortColors(int[] nums) {
        int low=0;
        int mid=0;
        int high=nums.length-1;
    while(mid<=high){
        if(nums[mid]==0){
            int temp = nums[mid];
            nums[mid]=nums[low];
            nums[low]=temp;

            low++;
            mid++;
        }
        else if (nums[mid]==1){

            mid++;
        }
        else{
            int temp = nums[mid];
            nums[mid]=nums[high];
            nums[high]=temp;

            high--;
        }
        }
    }
    void main() {
        colorsort cs = new colorsort();
        int[] n = {1,1,1,0,0,0,2,2,2};
        cs.sortColors(n);
        System.out.println(Arrays.toString(n));
    }
}

