class Solution {
    public int[] shuffle(int[] nums, int n) {
        int arr[]=new int[2*n];
        int p1=0;
        int p2=n;
        for(int i=0;i<2*n && i+1<2*n;i+=2){
            arr[i]=nums[p1++];
            arr[i+1]=nums[p2++];
        }
        return arr;
    }
}