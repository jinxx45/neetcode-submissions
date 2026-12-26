class Solution {
    public boolean checkInclusion(String s1, String s2) {
        int s1Len = s1.length();
        HashMap<Character, Integer> s1Freq = new HashMap<>();
        //count frequency of s1
        for(Character c: s1.toCharArray()){
            s1Freq.put(c, s1Freq.getOrDefault(c,0)+1);
        }

        //sliding window
        int left =0;
        int right =0;
        HashMap<Character,Integer> window = new HashMap<>();
        while(right<s2.length()){
            window.put(s2.charAt(right), window.getOrDefault(s2.charAt(right),0)+1);
            if(window.equals(s1Freq)){
                return true;
            }
            int windowLen = right-left+1;
            //shrink condition
            while(windowLen >= s1Len){
                Character toRemove = s2.charAt(left);
                if(window.get(toRemove)==1){
                    window.remove(toRemove);
                }else{
                    window.put(toRemove, window.get(toRemove)-1);
                }
                left++;
                windowLen = right-left+1;
            }
            right++;
        }
        return false;
    }
}
