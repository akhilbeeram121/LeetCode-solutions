class Solution {
    public int longestConsecutive(int[] nums) {
        int n = nums.length;
        HashSet<Integer> set = new HashSet<>();
        for(int i=0;i<n;i++) set.add(nums[i]);

        int len = 0;

        for(Integer val: set){
            long nmbr = val;
            int count = 0;
            if(! set.contains((int)(nmbr-1))){
                while(set.contains((int)nmbr)){
                    count += 1;
                    nmbr += 1;
                }
                len = (Math.max(count,len));
            }
        }
        return len;
    }
}