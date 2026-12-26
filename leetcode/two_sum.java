package leetcode;
import java.util.Arrays;

class two_sum{
    public int[] twoSum(int[] nums, int target) {

        Arrays.sort(nums);

        int min = 0;
        int max = nums.length - 1;

        while (min < max) {

            int temp = nums[min] + nums[max];

            if (temp > target) {
                max--;
            }
            else if (temp < target) {
                min++;
            }
            else {
            
                return new int[]{min,max};
            }
            
        }

        return new int[]{};
    }

    public static void main(String[] args) {

        two_sum s1 = new two_sum();

        int[] num = {1,5,3,4,2,5,6,7,8,9};
        int tr = 11;

        System.out.println(Arrays.toString(s1.twoSum(num, tr)));
    }
}
