class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        HashMap<Integer,Integer> countMap = new HashMap<>();
        for(int num: nums){
            countMap.put(num,countMap.getOrDefault(num,1)+1);
        }
       
        ArrayList<Integer> uniqueNumbers = new ArrayList<>(countMap.keySet());
        Collections.sort(uniqueNumbers, (num1,num2)->countMap.get(num2)-    countMap.get(num1));


        int []result = new int[k];
        for(int i =0; i<k; i++){
            result[i] = uniqueNumbers.get(i);
        }
        return result;

    }
}
