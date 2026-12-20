
class Solution {

    public long subArrayRanges(int[] nums) {

        int n = nums.length;

        long maxSum = 0;
        long minSum = 0;

        int[] left = new int[n];
        int[] right = new int[n];

        java.util.Stack<Integer> st = new java.util.Stack<>();

       
        for (int i = 0; i < n; i++) {

            while (!st.isEmpty() && nums[st.peek()] <= nums[i]) {
                st.pop();
            }

            left[i] = st.isEmpty() ? i + 1 : i - st.peek();

            st.push(i);
        }

        st.clear();

        for (int i = n - 1; i >= 0; i--) {

            while (!st.isEmpty() && nums[st.peek()] < nums[i]) {
                st.pop();
            }

            right[i] = st.isEmpty() ? n - i : st.peek() - i;

            st.push(i);
        }

        for (int i = 0; i < n; i++) {
            maxSum += (long) nums[i] * left[i] * right[i];
        }

        
        st.clear();

        for (int i = 0; i < n; i++) {

            while (!st.isEmpty() && nums[st.peek()] >= nums[i]) {
                st.pop();
            }

            left[i] = st.isEmpty() ? i + 1 : i - st.peek();

            st.push(i);
        }

        st.clear();

        for (int i = n - 1; i >= 0; i--) {

            while (!st.isEmpty() && nums[st.peek()] > nums[i]) {
                st.pop();
            }

            right[i] = st.isEmpty() ? n - i : st.peek() - i;

            st.push(i);
        }

        for (int i = 0; i < n; i++) {
            minSum += (long) nums[i] * left[i] * right[i];
        }

        return maxSum - minSum;
    }
}
