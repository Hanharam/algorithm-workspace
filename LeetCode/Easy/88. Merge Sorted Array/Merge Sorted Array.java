class Solution {
    public void merge(int[] nums1, int m, int[] nums2, int n) {
        int[] temp = new int[m + n];
        int a1 = 0;
        int a2 = 0;

        for(int i = 0; i < m + n; i++) {
            if(a1 < m && (a2 >= n || nums1[a1] < nums2[a2])) {
                temp[a1 + a2] = nums1[a1];
                a1++;
            } else {
                temp[a1 + a2] = nums2[a2];
                a2++;
            }
        }

        for (int i = 0; i < m + n; i++) {
            nums1[i] = temp[i];
        }
    }
}