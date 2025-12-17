class Solution {
    public void merge(int[] nums1, int m, int[] nums2, int n) {
        int indexnum1=m-1;
        int indexnum2=n-1;
        int indexmerged=m+n-1;
        while(indexnum2>=0){
            if(indexnum1>=0 &&  nums1[indexnum1]>nums2[indexnum2]){
                nums1[indexmerged]=nums1[indexnum1];
                indexnum1--;
            }
            else{
                nums1[indexmerged]=nums2[indexnum2];
                indexnum2--;
            }
            indexmerged--;
        }
    }
}