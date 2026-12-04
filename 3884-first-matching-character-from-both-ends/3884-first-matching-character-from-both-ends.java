class Solution {
    public int firstMatchingIndex(String s) {
        int n = s.length();
        int idx = -1;

        for(int i = 0;i <= n/2;i++){
            if(s.charAt(i) == s.charAt(n-i-1)){
                idx = i;
                break;
            }
        }
        return idx;
    }
}