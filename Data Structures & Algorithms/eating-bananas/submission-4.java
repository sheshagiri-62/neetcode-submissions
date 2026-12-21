class Solution {
    public int minEatingSpeed(int[] piles, int h) {
        
        int k=0;
        Arrays.sort(piles);
        int left=1;
        int right=piles[piles.length-1];
        int mid=1;
        int totalhrs=0;
        while(left<right){
            mid=left+(right-left)/2;
            totalhrs=totalhrs(piles,mid);
            if(totalhrs<=h){
                right=mid;
            }
            else{
                left=mid+1;
            }
        }
        return left;
        
    }
    int totalhrs(int[] piles , int hrs){
        int totalhrs=0;
        for(int i =0;i<piles.length;i++){
            totalhrs += (int) Math.ceil((double) piles[i] / hrs);
        }
        return totalhrs;
        }
}
