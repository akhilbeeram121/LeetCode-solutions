
class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
        HashMap<Integer, Integer> map = new HashMap<>();
        for(int i = 0; i < nums.length; i++){
            map.put(nums[i], i);
        }
        for(int i = 0; i < operations.length; i++){
            int thiss = operations[i][0];
            int that = operations[i][1];
            int index = map.get(thiss);
            nums[index] = that;
            map.remove(thiss);
            map.put(that, index);
        }
        return nums;
    }
}
