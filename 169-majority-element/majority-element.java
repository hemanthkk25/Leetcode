class Solution {
    public int majorityElement(int[] nums) {
        int max = 0;
        int maxele = nums[0];
        for (int i=0; i<nums.length;i++){
            int f = 0;
            for (int j=0; j<i; j++){
                if (nums[i]==nums[j]){
                    f=1;
                    break;
                }
            }
            if (f==1){
                continue;
            }
            int curcnt=0;
            for (int k=0; k<nums.length;k++){
                if (nums[i]==nums[k]){
                    curcnt++;
                }
            }
            if (curcnt>max){
                max=curcnt;
                maxele=nums[i];
            }
        }
        return maxele;
    }
}