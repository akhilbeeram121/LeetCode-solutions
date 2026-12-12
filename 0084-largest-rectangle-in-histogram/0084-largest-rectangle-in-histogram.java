class Solution {
    public static int[] leftsmall(int arr[],int n){
        int ansr[]=new int[n];
        Stack<Integer> st = new Stack<>();
        for(int i=0;i<n;i++){
            if(st.isEmpty()){
                ansr[i]=-1;
            }
            else{
                while(! st.isEmpty() && arr[st.peek()] >= arr[i]){
                    st.pop();
                }
                if(st.isEmpty()){
                   ansr[i]=-1;
                }
                else{
                    ansr[i]=st.peek();
                }
            }
            st.push(i);
        }
        return ansr;
    }
    public static int[] rytsmall(int arr[],int n){
        int ansr[]=new int[n];
        Stack<Integer> st = new Stack<>();
        for(int i=n-1;i>=0;i--){
            if(st.isEmpty()){
                ansr[i]=n;
            }
            else{
                while(! st.isEmpty() && arr[st.peek()] >= arr[i]){
                    st.pop();
                }
                if(st.isEmpty()){
                   ansr[i]=n;
                }
                else{
                    ansr[i]=st.peek();
                }
            }
            st.push(i);
        }
        return ansr;
    }
    public int largestRectangleArea(int[] arr) {
            int n=arr.length;
            long area=Integer.MIN_VALUE;
            if(n==1){
                return arr[0];
            }
            int leftarr[]=leftsmall(arr,n);
            int rightarr[]=rytsmall(arr,n);
            for(int i=0;i<n;i++){
                int width=rightarr[i]-leftarr[i]-1;
                int height=arr[i];
                long currarea=1L*width*height;
                area = Math.max(area,currarea);
            }
            return (int)area;
    }
}