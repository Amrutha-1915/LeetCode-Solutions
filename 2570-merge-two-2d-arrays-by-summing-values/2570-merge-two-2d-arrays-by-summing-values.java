class Solution {
    public int[][] mergeArrays(int[][] nums1, int[][] nums2) {
        List<int[]> l=new ArrayList<>();
        int i=0;
        int j=0;
        while(i<nums1.length && j<nums2.length){
            if(nums1[i][0]==nums2[j][0]){
                l.add(new int[]{
                    nums1[i][0],
                    nums1[i][1]+nums2[j][1]
                });
                i++;
                j++;
            }
            else if(nums1[i][0]<nums2[j][0]){
                l.add(nums1[i]);i++;
            }
            else{
                l.add(nums2[j]);j++;
            }
        }
        while(i<nums1.length){
              l.add(nums1[i]);
              i++;
        }
        while(j<nums2.length){
            l.add(nums2[j]);
            j++;
        }
        return l.toArray(new int[l.size()][]);
    }
}