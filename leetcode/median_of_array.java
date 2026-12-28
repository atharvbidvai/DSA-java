package leetcode;

import java.util.Arrays;

//leetcode 4
public class median_of_array {
     public double findMedianSortedArrays(int[] nums1, int[] nums2) {
        int n1=nums1.length;
        int n2=nums2.length;
        int i=0;
        int j=0;
        int k=0;
        int[] arr= new int[n1+n2];

       
       while(i<n1){
         if (nums1[i] < nums2[j]) {
                arr[k++] = nums1[i++];
            } else {
                arr[k++] = nums2[j++];
            }
       }
       while(j<n2){
         if (nums1[i] < nums2[j]) {
                arr[k++] = nums1[i++];
            } else {
                arr[k++] = nums2[j++];
            }
       }
       int len=arr.length;
       if (len % 2 == 1) {
            return arr[len / 2];
        }

        return (arr[len / 2] + arr[len / 2 - 1]) / 2.0;
    
       
       
      



    }
    
    void main() {
        median_of_array ma=new median_of_array();
        int[] num1={1,2,3,5,6,8};
        int[] num2={2,3,4,7,9};
        ma.findMedianSortedArrays(num1, num2);
        System.out.println("");
        System.out.println(ma.findMedianSortedArrays(num1, num2));
    }
}
