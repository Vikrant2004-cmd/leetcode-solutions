class Solution {
    public int[] replaceElements(int[] nums ) {
        int greatest = nums[nums.length-1];
        nums[nums.length-1] = -1;
        for(int i = nums.length-2 ; i>= 0 ; i--){
            int temp = nums[i];
            nums[i] = greatest ; 
            if(temp> greatest){
                greatest = temp;
            }

            
        }
        return nums; 
    }
}