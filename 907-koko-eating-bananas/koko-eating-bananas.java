class Solution {
    public int minEatingSpeed(int[] piles, int h) {
        int n = piles.length;
        int l = 1;
        int r = piles[0];
        for(int el : piles) r = Math.max(r, el);
        while(l < r){
            int m = l + (r - l) / 2;
            int ans = canEat(piles, h, m);
            if(ans <= h) {
                r = m;
            }
            else l = m + 1;
        }
        return l;   
    }
    public int canEat(int[] piles, int h, int m){
        int ans = 0;
        for(int el : piles){
            ans += (el + m - 1) / m;
            if(ans > h) return ans;
        }
        return ans;
    }
}