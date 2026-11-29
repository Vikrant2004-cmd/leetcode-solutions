class Solution {
    public int findNumbers(int[] nums) {
        int count = 0 ; 
        for(int i = 0 ; i < nums.length ; i ++){
            int current = nums[i];
            int  digits = 1 ;  
            while(current/10!=0){
                digits++;
                current = current/10;


            }
            if(digits%2==0){
                count++;
            }
        }
        return count ; 
    }
}