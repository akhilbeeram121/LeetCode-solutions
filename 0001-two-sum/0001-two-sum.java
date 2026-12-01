class Solution {
    public int[] twoSum(int[] nums, int target) {
        
        int n = nums.length;

        HashMap<Integer,int[]> map = new HashMap<>();

        for(int i=0;i<n;i++){
            if(map.containsKey(nums[i])){
                map.get(nums[i])[1] = i;
            }
            else{
                int arr[] = new int[2];
                arr[0] = i;
                map.put(nums[i],arr);
            }
        }
        
        Arrays.sort(nums);


        int l=0,r=n-1;
        while(l<r){
            int sum = nums[l]+nums[r];

            if(sum == target && nums[l]==nums[r]) return map.get(nums[l]);
            else if(sum == target && nums[l]!=nums[r]) return new int[]{(map.get(nums[l])[0]),map.get(nums[r])[0]};
            if(sum > target){
                r--;
            }
            else l++;
        }

        return nums;
    }
}