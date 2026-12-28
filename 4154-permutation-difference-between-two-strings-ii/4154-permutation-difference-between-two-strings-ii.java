class Solution {
    public long findPermutationDifference(String s, String t) {
        long x=0;
        int [] alpha = new int[26];
        for(int i=0;i<s.length();i++){
            alpha[s.charAt(i) - 'a']++;
            alpha[t.charAt(i) - 'a']--;
            for(int j=0;j<26;j++){
                x+=Math.abs(alpha[j]);
            }
            
        }
        return x;
    }
}