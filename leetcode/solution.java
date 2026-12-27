package leetcode;

class solution {
    public double findMedianSortedArrays(int[] nums1, int[] nums2) {

        int m = nums1.length;
        int n = nums2.length;

        int[] arr = new int[m + n];

        int i = 0, j = 0, k = 0;

        while (i < m && j < n) {
            if (nums1[i] < nums2[j]) {
                arr[k++] = nums1[i++];
            } else {
                arr[k++] = nums2[j++];
            }
        }

        while (i < m) {
            arr[k++] = nums1[i++];
        }

        while (j < n) {
            arr[k++] = nums2[j++];
        }

        int len = arr.length;

        if (len % 2 == 1) {
            return arr[len / 2];
        }

        return (arr[len / 2] + arr[len / 2 - 1]) / 2.0;
    }
    void main() {
        solution s=new solution();
        int[] num1={1,2,3,5,6,8};
        int[] num2={2,3,4,7,9};
        System.out.println(s.findMedianSortedArrays(num1, num2));
    }
}
