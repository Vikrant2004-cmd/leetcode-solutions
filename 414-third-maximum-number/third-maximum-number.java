class Solution {
    public int thirdMax(int[] nums) {

        Arrays.sort(nums);
        int j = 1 ;
        int current = nums[0];
        for(int i = 1 ; i < nums.length ; i++){
            if(nums[i]!=current){
                nums[j] = nums[i];
                current = nums[i];
                j++;
            }
            
        }
        if(j>=3){
            return nums[j-3];
        }
        else{
            return nums[nums.length-1];
        }
    }
}
