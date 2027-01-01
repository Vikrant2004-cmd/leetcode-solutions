class Solution {
    public boolean validMountainArray(int[] nums) {
        if(nums.length<3){
            return false;
        }
        int dis = 0 ;
        int flag = 0 ;
        for(int i  = 1 ; i < nums.length ; i ++){
            if(nums[i]==nums[i-1]){
                return false;
            }
            if((nums[i]<nums[i-1] ) && flag ==0){
                flag = 1 ;
                dis = i ;  
            }
            if(nums[i]>nums[i-1]&& flag == 1 ){
                return false ; 
            }
        }
        if((flag==1)&& dis != 1){
            return true ; 
        }
        else{
            return false ; 
        }

        
    }
}