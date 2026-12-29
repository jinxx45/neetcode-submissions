class Solution {
    public int[] maxSlidingWindow(int[] nums, int k) {
        int result[] = new int[nums.length-k+1];
        Deque<Integer> deque = new ArrayDeque<>();
        int left=0;
        int right=0;

        while(right< nums.length){

            //clean the back
            while(!deque.isEmpty() && nums[deque.peekLast()]< nums[right]){
                deque.pollLast();
            }
            //adding element to the window
            deque.offerLast(right);

            //check the window size
            if(deque.peekFirst() < left){
                deque.pollFirst();
            }

            //store max if the window is full
            if(right-left +1 ==k){
                result[left]=nums[deque.peekFirst()];
                left++;
            }
            right++;
        }
        return result;
    }
    
}
