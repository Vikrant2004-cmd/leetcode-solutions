
class Solution {
    public void duplicateZeros(int[] arr) {
        int[] result = new int[arr.length];
        for(int i = 0 ; i < arr.length ; i ++){
            result[i] = arr[i];
        }
        int j = 0 ; 
        for(int i = 0 ; i < arr.length ; i++){
            if(result[j]==0){
                arr[i] = 0 ;
                if(i!=arr.length-1){
                    arr[i+1]=0;
                }
                i++;
                j++;
            }
            else{
                arr[i] = result[j];
                j++;
            }
            
        }
    }
}