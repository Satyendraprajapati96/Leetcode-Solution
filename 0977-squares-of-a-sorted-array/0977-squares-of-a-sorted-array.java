class Solution {
    public int[] sortedSquares(int[] nums) {
        int n=nums.length;

        int [] result= new int[n];
        int L=0;
        int R=n-1;
        int idx=n-1;
        while(L<=R){
            int LS=nums[L]* nums[L];
            int RS= nums[R]* nums[R];
            if(LS>RS){
                result[idx]=LS;
                L++;
            } else {
                result[idx]=RS;
                R--;
            }
            idx--;
        }
        return result;
    }
}