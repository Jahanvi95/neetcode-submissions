class Solution {
    public int longestConsecutive(int[] nums) {
        HashMap<Integer, Boolean> lcs = new HashMap();
        int longestLength = 0;

        for(int num : nums){
            lcs.put(num, false);
        }
 
        for (int num : nums) {
           int currentLength = 1;

            int nextNum = num + 1;
            while (lcs.containsKey(nextNum) && lcs.get(nextNum) == false) {
                currentLength++;
                lcs.put(nextNum, true);
                nextNum++;
            }

            int prvNum = num - 1;
            while (lcs.containsKey(prvNum) && lcs.get(prvNum) == false) {
                currentLength++;
                lcs.put(prvNum, true);
                prvNum--;
            }
            longestLength = Math.max(longestLength,currentLength);
        }
        return longestLength;
    }
}
