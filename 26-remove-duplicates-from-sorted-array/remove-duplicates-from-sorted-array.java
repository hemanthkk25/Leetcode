class Solution {
    public int removeDuplicates(int[] nums) {

        int p = 0;
        
        for (int i = 0; i < nums.length; i++){
            int flag = 0;
            for (int j=0; j<i; j++){
                if (nums[j]==nums[i]){
                    flag = 1;
                    break;
                }
            }

            if (flag==0){
                nums[p]=nums[i];
                p++;
                
            }
            
            
            

        }
        return p;
    }
}