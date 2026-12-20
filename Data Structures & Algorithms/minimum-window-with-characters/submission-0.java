class Solution {
    public String minWindow(String s, String t) {
        int left=0;
        int right=0;
        int minlength=Integer.MAX_VALUE;
        int[] freq = new int[128];
        int count=0;
        int sindex=-1;
        for(int i =0;i<t.length();i++){
            freq[t.charAt(i)]++;
        }
        while(right<s.length()){
            if(freq[s.charAt(right)]>0){
                count++;
            }
            freq[s.charAt(right)]--;
            while(count==t.length()){
                if(right-left+1<minlength){
                    minlength=right-left+1;
                    sindex=left;
                }
                freq[s.charAt(left)]++;
                if(freq[s.charAt(left)]>0){count--;}
                left++;
            }
            right++;
        }
        if(sindex==-1){
            return "";
        }
        else{
            return s.substring(sindex, sindex + minlength);
        }
    }
}