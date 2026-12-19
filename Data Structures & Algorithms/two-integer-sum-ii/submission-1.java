class Solution {
    public int[] twoSum(int[] numbers, int target) {
        //keep the right at the lowest or equal to target. 
        int right = numbers.length-1;
        int left =0;
        
        //two pointer. move right if target is > , and vice versa. 
        while(left< right){
            int sum = numbers[left] + numbers[right];
            if( sum == target){
                return new int[]{left+1,right+1};
            }else if(sum > target){
                right--;
            }else if(sum < target){
                left++;
            }
        }
        return new int[] {0,0};
    }
}
