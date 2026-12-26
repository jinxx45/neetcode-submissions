class Solution {
    public static boolean isGoodWindow(HashMap<Character, Integer> window, HashMap<Character,Integer> tFreq){
        for(Character c: tFreq.keySet()){
            if(window.getOrDefault(c,0) < tFreq.get(c)) return false;
        }
        return true;
    }

    public String minWindow(String s, String t) {
        HashMap<Character,Integer> tFreq = new HashMap<>();
        //count frequencies of t
        for(Character c: t.toCharArray()){
            tFreq.put(c, tFreq.getOrDefault(c,0)+1);
        }
        //sliding window
        int left =0;
        int right =0;
        int start =0;
        int minLen = Integer.MAX_VALUE;
        HashMap<Character, Integer> window = new HashMap<>();
        while(right< s.length()){
            Character rightChar = s.charAt(right);
            window.put(rightChar, window.getOrDefault(rightChar,0)+1);
            //shrink condition
            while(isGoodWindow(window, tFreq)){
                if(right-left+1 < minLen){
                    minLen = right-left+1;
                    start = left;
                }
                Character toRemove = s.charAt(left);
                if(window.get(toRemove)==1) window.remove(toRemove);
                else window.put(toRemove, window.get(toRemove)-1);
                left++;
            }
            right++;   
        }
        if(minLen == Integer.MAX_VALUE) return "";
        return s.substring(start, start+minLen);
    }
}
