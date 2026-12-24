class Solution {
    public int characterReplacement(String s, int k) {
        HashMap<Character,Integer> countMap = new HashMap<>();
        int left =0, right =0;
        int maxLength =0;
        int maxFrequentElement=0;
        while(right< s.length()){
            countMap.put(s.charAt(right), countMap.getOrDefault(s.charAt(right),0)+1);
            maxFrequentElement = Collections.max(countMap.values());
            while((right - left + 1) - maxFrequentElement > k){
                if(countMap.get(s.charAt(left))==1){
                    countMap.remove(s.charAt(left));
                }else{
                    countMap.put(s.charAt(left), countMap.get(s.charAt(left)) - 1);
                }
                left++;
                maxFrequentElement = Collections.max(countMap.values());
            }
            
            maxLength = Math.max(maxLength, right - left + 1);
            right++;
        }
        return maxLength;
    }
}