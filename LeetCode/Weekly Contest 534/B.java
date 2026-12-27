// https://leetcode.com/problems/permutation-difference-between-two-strings-ii/description/

class Solution {
    public long findPermutationDifference(String s, String t) {
        long ans = 0;
        List<List<Integer>> s1 = new ArrayList<>();
        List<List<Integer>> t1 = new ArrayList<>();
        for(int i = 0 ; i < 26 ; i++){
            s1.add(new ArrayList<>());
            t1.add(new ArrayList<>());
        }
        for(int i = 0 ; i < s.length() ; i++){
            char ch1 = s.charAt(i);
            int k1 = ch1-'a';
            s1.get(k1).add(i);

            char ch2 = t.charAt(i);
            int k2 = ch2-'a';
            t1.get(k2).add(i);
        }

        for(int i = 0 ; i < 26 ; i++){
            if(s1.get(i).size() > 0){
                // Collections.sort(s1.get(i));
                // Collections.sort(t1.get(i));
                for(int j = 0 ; j < s1.get(i).size() ; j++){
                    ans += Math.abs(s1.get(i).get(j) - t1.get(i).get(j));
                }
            }
        }
        return ans;
    }
}