// https://leetcode.com/problems/number-of-subarrays-with-bitwise-and-equal-to-gcd-i/description/


class Solution {

    record State(int andVal, int gcdVal) {}

    private int gcd(int a, int b){
        if(b == 0){
            return a;
        }
        return gcd(b, a%b);
    }

    public long countSubarrays(int[] nums) {
        long ans = 0;
        Map<State, Long> prev = new HashMap<>();
        for(int num : nums){
            Map<State, Long> curr = new HashMap<>();
            curr.put(new State(num , num) , 1l);
            for(Map.Entry<State, Long> entry : prev.entrySet()){
                State oldState = entry.getKey();
                long freq = entry.getValue();
                int newAnd = oldState.andVal & num;
                int newGcd = gcd(oldState.gcdVal, num);
                State newState = new State(newAnd, newGcd);
                curr.merge(newState, freq, Long::sum);
            }
            for(Map.Entry<State, Long> entry : curr.entrySet()){
                State state = entry.getKey();
                if(state.andVal() == state.gcdVal){
                    ans += entry.getValue();
                }
            }
            prev = curr;
        }
        return ans;
        // long ans = nums.length;
        // for(int i = 0 ; i < nums.length ; i++){
        //     int bitAnd = nums[i];
        //     int gcd = 0;
        //     for(int j = i+1 ; j < nums.length ; j++){
        //         bitAnd = bitAnd & nums[j];
        //         gcd = gcd(gcd, nums[j]);
        //         if(bitAnd == gcd) ans++;
        //     }
        // }
        // return ans;
    }
}