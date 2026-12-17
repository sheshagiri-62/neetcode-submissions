class Solution {
    public int characterReplacement(String s, int k) {
        int[] count =new int[26];
        int left=0;
        int maxfreq=0;
        int maxlength=0;
        for(int right=0;right<s.length();right++){
            count[s.charAt(right)-'A']++;
            maxfreq=Math.max(count[s.charAt(right)-'A'],maxfreq);
            if((right-left+1)-maxfreq>k){
                count[s.charAt(left)-'A']--;
                left++;
            }
            maxlength=Math.max(right-left+1,maxlength);
        }
        return maxlength;
    }
}
