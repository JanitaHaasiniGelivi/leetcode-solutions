class Solution {
    public boolean isHappy(int n) {
        if(n<0){
            return false;
        }
        HashSet <Integer> set = new HashSet<>();
        while(n!=1){
            if(set.contains(n)){
                return false;
            }
            set.add(n);

            int sum=0;

            while(n>0){
                int rem = n%10;
                sum=sum+rem*rem;
                 n=n/10;
            }
             n=sum;
        }
        return true;
       
    }
}