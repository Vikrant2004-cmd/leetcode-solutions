class Solution {
    public int[] plusOne(int[] nums) {
        int flag = 0 ;
        for(int i = 0 ; i < nums.length ; i++){
            if(nums[i]!=9){
                flag =  1 ; 
            }
        }
        if(flag==0){
            int[] result = new int[nums.length+1];
            result[0] = 1 ; 
            for(int i = 1 ; i < result.length ; i ++){
                result[i] = 0 ;
            }
            return result ; 
        }
        int sum = 0 ; 
        int carry = 1 ; 
        for(int i = nums.length-1 ; i >= 0 ; i--){
            sum = nums[i] + carry  ; 
            carry = 0 ; 
            if(sum <= 9 ){
                nums[i] = sum ; 
            }
            else{
                nums[i] = 0 ; 
                carry = 1 ; 

            }
            sum = 0 ; 

        }
        return nums ; 
    }
}