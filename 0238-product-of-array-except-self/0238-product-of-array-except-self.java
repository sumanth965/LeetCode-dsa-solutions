class Solution {
    public int[] productExceptSelf(int[] nums) {
        int str[] = new int[nums.length];
        str[0]=1;
        for(int i=1;i<nums.length;i++){
            str[i]=str[i-1]*nums[i-1];
        }
        int right=1;
        for(int i=nums.length-1;i>=0;i--){
            str[i]=str[i]*right;
            right=right*nums[i];
        }
        return str;
    }
}