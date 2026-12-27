// https://leetcode.com/problems/maximum-reachable-level/description/

class Solution {
    public int maxLevel(int x, int fastRate, int slowRate, int t) {
        int diff = 0;
        while(diff < t && x < 100){
            if(x < 70){
                if(diff + fastRate > t){
                    break;
                }
                x++;
                diff += fastRate;
            }else{
                if(diff + slowRate > t){
                    break;
                }
                x++; 
                diff += slowRate;
            }
            System.out.println(diff);
        }
        return x;
    }
}