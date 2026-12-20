class Solution {
    public int characterReplacement(String s, int k) {

        int i = 0;
        int maxLen = 0;
        int maxFreq = 0;

        HashMap<Character, Integer> map = new HashMap<>();
        for(int j = 0; j < s.length(); j++){
            char ch = s.charAt(j);
            map.put(ch, map.getOrDefault(ch, 0)+1);

            maxFreq = Math.max(maxFreq, map.get(ch));

            if((j - i + 1) - maxFreq > k ){
                char left = s.charAt(i);
                map.put(left , map.get(left) - 1);
                i++;
            }
            maxLen = Math.max(maxLen, j - i + 1);
        }
        return maxLen;
        

        
    }
}
