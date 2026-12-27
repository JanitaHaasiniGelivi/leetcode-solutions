class Solution {
    public int[] twoSum(int[] numbers, int target) {
      /*  class Solution {
    public int[] twoSum(int[] numbers, int target) {
        int n=numbers.length;
        
        for(int i=0;i<n;i++){
            for(int j=i+1;j<n;j++){
                if(numbers[i]+numbers[j]==target){
                   return new int []{i+1,j+1};
                }
            }

        }
        return new int[0];
    }
}
*/
        int l=0;
        int r=numbers.length-1;
        while(l<r){
            int sum=numbers[l]+numbers[r];
            if(sum==target){
                return new int[]{l+1,r+1};
            }else if(sum>target){
                r--;
            }else{
                l++;
            }
        }
        return new int[]{};
    }
}