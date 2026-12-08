class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        int n = nums.length;
        HashMap<Integer,Integer> map = new HashMap<>();

        for(int i = 0;i<n;i++){
            if(! map.containsKey(nums[i])){
                map.put(nums[i],1);
                continue;
            }
            map.put(nums[i] , map.get(nums[i])+1);
        }

        Comparator<Integer> com = (a,b) -> Integer.compare(map.get(b), map.get(a));

        List<Integer> list = new ArrayList<>(map.keySet());

        Collections.sort(list , com);

        int arr[] = new int[k];
        for(int i=0;i<k;i++){
            arr[i] = list.get(i);
        }
        return arr;


    }
}