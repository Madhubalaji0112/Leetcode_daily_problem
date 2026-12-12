class Solution {
    public int[] findIntersectionValues(int[] nums1, int[] nums2) {
        int cou1 = 0,cou2 =0;
        int[] list =  new int[101];
        for(int i:nums2){
            list[i]++;
        }
        for(int i=0;i<nums1.length;i++){
            if(list[nums1[i]]>0) cou1++;
        }
        int[] list2 = new int[101];
        for(int i:nums1){
            list2[i]++;
        }
        for(int i=0;i<nums2.length;i++){
            if(list2[nums2[i]]>0) cou2++;
        }
        int[] res = {cou1,cou2};
        return res;
    }
}