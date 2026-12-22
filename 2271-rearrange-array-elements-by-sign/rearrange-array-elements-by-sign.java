class Solution {

    public int[] rearrangeArray(int[] nums) {
        int[] arr = new int[nums.length];
        int k=0;
        int p=0;
        for (int i=0;i<nums.length;i++){
            if (nums[i]>0){
                arr[p]=nums[i];
                p++;
                for (int j=k; j<nums.length; j++){
                    if (nums[j]<0){
                        arr[p]=nums[j];
                        p++;
                        k=j;
                        k++;
                        break;
                    }
                }
            }
        }
        return arr;
    }
}