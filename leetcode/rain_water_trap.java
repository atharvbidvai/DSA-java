package leetcode;
public class rain_water_trap {
    public void trap(int[] arr){
        int left =0 , right =arr.length-1;
        int total=0;
        int leftmax=0;
        int rightmax=0;

       while(left<right){
             
                if(arr[left]<=arr[right]){

                    if(arr[left]>leftmax){
                    leftmax=arr[left];
                }
                else{
                    total +=leftmax - arr[left];
                }
                    left++;

                }

                else{
                    if(arr[right]>=rightmax){
                    rightmax=arr[right];
                }
                else{
                    total += rightmax-arr[right];
                }
                    right--;
                }
            }

System.out.println(total);
    }
    void main() {
        int[] arr ={0,1,0,2,1,0,1,3,2,1,2,1};
        rain_water_trap rw = new rain_water_trap();
        rw.trap(arr);
    }
}
