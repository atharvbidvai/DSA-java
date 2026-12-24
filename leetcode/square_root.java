package leetcode;
class square_root{
    public int mySqrt(int x) {

        int low=0;
        int high = x;
        int ans=0;

        while(low<=high){
            int mid = low + (high-low)/2;
            if(mid <= x/mid){
                ans=mid;
                low = mid+1;
            }
            else{
                high=mid-1;
            }
        }                                                              
        return ans;  
        }
void main() {
    square_root sr=new square_root();
    System.out.println(sr.mySqrt(9));

}
}





/*class Solution {
    public int mySqrt(int x) {

        int low=0;
        int high = x;
        int ans=0;

        while(low<=high){
            int mid = low + (high-low)/2;
            if(mid == 0 || mid <= x/mid){
                ans=mid;
                low = mid+1;
            }
            else{
                high=mid-1;
            }
        }                                                              
        return ans;  
    }
} */