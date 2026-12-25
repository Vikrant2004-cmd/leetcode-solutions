class Solution {
    public int[] sortedSquares(int[] nums) {
        int[] result = new int[nums.length] ;
        if(nums.length==1){
            result[0] = nums[0]*nums[0];
            return result ; 
        }
        int pivot = 0;
        for(int i = 1; i < nums.length ; i++){
            if(Math.abs(nums[i])<Math.abs(nums[pivot])){
                pivot = i;
            }
        }
        result[0] = nums[pivot]*nums[pivot];
        int j = pivot - 1 ; 
        int k = pivot + 1 ; 
        int i = 1 ; 
        while(j>=0 && k<nums.length){
            if(Math.abs(nums[j])<Math.abs(nums[k])){
                result[i] = nums[j]*nums[j];
                j--;
                i++;
            }
            else if(Math.abs(nums[j])==Math.abs(nums[k])){
                result[i] = nums[j]*nums[j];
                i++;
                result[i] = nums[k]*nums[k];
                i++;
                j--;
                k++;
            }
            else{
                result[i] = nums[k]*nums[k];
                k++;
                i++;
            }
        }
        if(j>=0){
            while(j>=0){
                result[i] = nums[j]*nums[j];
                j--;
                i++;

            }
        }
        else if(k<nums.length){
            while(k<nums.length){
                result[i] = nums[k]*nums[k];
                i++;
                k++;
            }
        }
        return result ; 
    }
}
