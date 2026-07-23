class Solution {
    public double findMedianSortedArrays(int[] nums1, int[] nums2) {
        int n = nums1.length;
        int m = nums2.length;
        int size = m+n;
        int i=0, j=0, m1=0, m2=0;

        for(int k=0; k<=(m+n)/2; k++){
            m1=m2;

            if(i!=n && j!=m){
                if(nums1[i]>nums2[j])
                    m2=nums2[j++];
                else
                    m2 = nums1[i++];
            }
            else if(i<n)
                m2 = nums1[i++];
            else 
                m2 = nums2[j++];
        }  
        if(size%2==0){
            double ans = ((double)m1 + (double)m2)/ 2;
             return ans ;
        }
        else
         return (double) m2;
    }
    
}