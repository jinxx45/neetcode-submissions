class Solution {
    public static String delimitter = "#";

    public String encode(List<String> strs) {
        
        String encodedString = "";
        for(String str: strs){
            encodedString = encodedString + str.length() + delimitter + str;
        }
        //System.out.println(encodedString);
        return encodedString;
    }

    public List<String> decode(String str) {
        List<String> decodedStringList = new ArrayList<>();
        int i=0;
        while(i < str.length()){
            int delimIndex = str.indexOf(delimitter,i);
            int length = Integer.parseInt(str.substring(i,delimIndex));
            int startIndex = delimIndex +1;
            int endIndex = delimIndex + length +1;
            String word = str.substring(startIndex,endIndex);
            decodedStringList.add(word);
            i= endIndex;
        }
        return decodedStringList;
    }
}