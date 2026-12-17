class Solution {
    public int findLengthOfLCIS(int[] nums) {
        int flag = 1;     
        int counter = 1;   
        
        for(int i = 1; i < nums.length; i++){
            if(nums[i]> nums[i - 1]){
                flag++;
                counter = Math.max(counter, flag);
            } else {
                flag = 1;
        }
        
    } 
        return counter;   
    }
}