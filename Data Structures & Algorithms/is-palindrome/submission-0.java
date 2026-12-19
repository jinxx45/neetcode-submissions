class Solution {
    public boolean isPalindrome(String s) {
        String normalisedString = s.replaceAll("[^a-zA-Z0-9]+", "").toLowerCase();
        System.out.println(normalisedString);

        int left=0;
        int right=normalisedString.length()-1;

        while(left<right){
            if(normalisedString.charAt(left) != normalisedString.charAt(right)){
                return false;
            }
            left++;
            right--;
        }

        return true;
    }
}
