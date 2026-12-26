class Solution {
    public int lengthOfLongestSubstring(String s) {
        StringBuilder res = new StringBuilder();
        int max=0;

        for (int i=0;i<s.length();i++) {
            res.setLength(0);
            
            for (int j=i;j<s.length();j++){
                char ch = s.charAt(j);
                if (res.indexOf(String.valueOf(ch))!=-1) {
                    break;
                }
                res.append(ch);
                max=Math.max(max,res.length());
            }
        }
        return max;
    }
}