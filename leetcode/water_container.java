package leetcode;
class water_container {
    public int maxArea(int[] height) {
        int left =0;
        int right = height.length-1;
        int h=0;
        int w=0;
        int maxwater=0;

        while(left<right){
            w=right-left;
            h=Math.min(height[left], height[right]);
            int area = w*h;

            maxwater=Math.max(maxwater, area);


            if(height[left]<height[right]){
                left++;
            }
            else{
                right--;
            }


        }
        return maxwater;
    }

    public static void main(String[] args) {
        water_container s=new water_container();
        int[] height={1,8,6,2,5,4,8,3,7};
        int result = s.maxArea(height);
        System.out.println(result);
    }
}
