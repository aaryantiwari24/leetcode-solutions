class Solution {
    public int[] canSeePersonsCount(int[] arr) {
        Stack<Integer> st = new Stack();
        int n=arr.length;
        int[] arr2 = new int[n];
        st.push(arr[n-1]);
        arr[n-1]=0;
        for(int i=n-2;i>=0;i--){
            int count=0;
            while(arr[i]>=st.peek() && st.size()>0){
                st.pop();
                count++;
                if(st.size()==0)break;
            }
            if(st.size()==0) st.push(arr[i]);
            if(st.peek()>arr[i]){
                st.push(arr[i]);
                count++;
            }
            arr2[i]=count;
        }
        return arr2;
    }
}